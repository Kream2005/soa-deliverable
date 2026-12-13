package fr.insa.ecommerce.order.service;

import java.util.List;

import fr.insa.ecommerce.order.dto.OrderRequest;
import fr.insa.ecommerce.order.dto.OrderResponse;
import fr.insa.ecommerce.order.enums.OrderStatus;

public interface OrderService {

    OrderResponse create(OrderRequest request);

    OrderResponse update(Long id, OrderRequest request);

    void delete(Long id);

    OrderResponse findById(Long id);

    List<OrderResponse> findAll();

    List<OrderResponse> findPending();

    OrderResponse updateStatus(Long id, OrderStatus status);

    boolean checkStock(Long productId, int quantity);
}
