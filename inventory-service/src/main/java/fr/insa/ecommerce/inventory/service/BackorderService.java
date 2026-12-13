package fr.insa.ecommerce.inventory.service;

import java.util.List;

import fr.insa.ecommerce.inventory.dto.BackorderResponse;

public interface BackorderService {

    List<BackorderResponse> findWaiting();

    int fulfilWaiting();

    int notifyOrders();
}
