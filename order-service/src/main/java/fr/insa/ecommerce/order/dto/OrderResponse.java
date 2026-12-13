package fr.insa.ecommerce.order.dto;

import fr.insa.ecommerce.order.enums.OrderStatus;

public record OrderResponse(Long id, Long customerId, Long productId, int quantity, OrderStatus status) {}
