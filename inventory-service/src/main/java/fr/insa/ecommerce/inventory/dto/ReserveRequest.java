package fr.insa.ecommerce.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReserveRequest(@NotNull Long orderId, @NotNull Long productId, @Min(1) int quantity) {}
