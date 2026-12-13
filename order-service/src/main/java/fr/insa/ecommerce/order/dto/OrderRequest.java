package fr.insa.ecommerce.order.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderRequest(@NotNull Long customerId, @NotNull Long productId, @Min(1) int quantity) {}
