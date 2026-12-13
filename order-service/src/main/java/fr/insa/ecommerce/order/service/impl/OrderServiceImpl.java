package fr.insa.ecommerce.order.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import fr.insa.ecommerce.order.client.CustomerClient;
import fr.insa.ecommerce.order.client.InventoryClient;
import fr.insa.ecommerce.order.dto.OrderRequest;
import fr.insa.ecommerce.order.dto.OrderResponse;
import fr.insa.ecommerce.order.dto.ReserveRequest;
import fr.insa.ecommerce.order.entity.Order;
import fr.insa.ecommerce.order.enums.OrderStatus;
import fr.insa.ecommerce.order.exception.ApiException;
import fr.insa.ecommerce.order.mapper.OrderMapper;
import fr.insa.ecommerce.order.repository.OrderRepository;
import fr.insa.ecommerce.order.service.OrderService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final InventoryClient inventoryClient;
    private final OrderMapper mapper;

    @Override
    public OrderResponse create(OrderRequest request) {
        Boolean customerExists = customerClient.exists(request.customerId());
        if (customerExists == null) {
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "customer-service unavailable");
        }
        if (!customerExists) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Unknown customer " + request.customerId());
        }

        Order order = orderRepository.save(mapper.toEntity(request));

        String result = inventoryClient
                .reserve(new ReserveRequest(order.getId(), order.getProductId(), order.getQuantity()))
                .status();
        if ("UNAVAILABLE".equals(result)) {
            orderRepository.delete(order);
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "inventory-service unavailable, try again later");
        }

        order.setStatus(switch (result) {
            case "RESERVED" -> OrderStatus.CONFIRMED;
            case "BACKORDERED" -> OrderStatus.PENDING_STOCK;
            default -> OrderStatus.REJECTED;
        });
        return mapper.toResponse(orderRepository.save(order));
    }

    @Override
    public OrderResponse update(Long id, OrderRequest request) {
        Order order = getOrThrow(id);
        order.setProductId(request.productId());
        order.setQuantity(request.quantity());
        return mapper.toResponse(orderRepository.save(order));
    }

    @Override
    public void delete(Long id) {
        orderRepository.delete(getOrThrow(id));
    }

    @Override
    public OrderResponse findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    @Override
    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public List<OrderResponse> findPending() {
        return orderRepository.findByStatus(OrderStatus.PENDING_STOCK).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public OrderResponse updateStatus(Long id, OrderStatus status) {
        Order order = getOrThrow(id);
        order.setStatus(status);
        return mapper.toResponse(orderRepository.save(order));
    }

    @Override
    public boolean checkStock(Long productId, int quantity) {
        Boolean ok = inventoryClient.check(productId, quantity);
        if (ok == null) {
            throw new ApiException(HttpStatus.SERVICE_UNAVAILABLE, "inventory-service unavailable");
        }
        return ok;
    }

    private Order getOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Order not found: " + id));
    }
}
