package fr.insa.ecommerce.inventory.dto;

import fr.insa.ecommerce.inventory.enums.BackorderStatus;

public record BackorderResponse(Long id, Long orderId, Long productId, int quantity, BackorderStatus status) {}
