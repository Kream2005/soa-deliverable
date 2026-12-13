package fr.insa.ecommerce.order.dto;

public record ReserveRequest(Long orderId, Long productId, int quantity) {}
