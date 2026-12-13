package fr.insa.ecommerce.order.mapper;

import org.springframework.stereotype.Component;

import fr.insa.ecommerce.order.dto.OrderRequest;
import fr.insa.ecommerce.order.dto.OrderResponse;
import fr.insa.ecommerce.order.entity.Order;
import fr.insa.ecommerce.order.enums.OrderStatus;

@Component
public class OrderMapper {

    public Order toEntity(OrderRequest request) {
        return Order.builder()
                .customerId(request.customerId())
                .productId(request.productId())
                .quantity(request.quantity())
                .status(OrderStatus.NEW)
                .build();
    }

    public OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getCustomerId(),
                order.getProductId(),
                order.getQuantity(),
                order.getStatus());
    }
}
