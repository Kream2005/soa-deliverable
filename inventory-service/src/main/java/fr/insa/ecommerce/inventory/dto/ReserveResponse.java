package fr.insa.ecommerce.inventory.dto;

import fr.insa.ecommerce.inventory.enums.ReservationResult;

public record ReserveResponse(ReservationResult status) {}
