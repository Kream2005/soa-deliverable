package fr.insa.ecommerce.order.client.fallback;

import org.springframework.stereotype.Component;

import fr.insa.ecommerce.order.client.InventoryClient;
import fr.insa.ecommerce.order.dto.ReserveRequest;
import fr.insa.ecommerce.order.dto.ReserveResponse;

@Component
public class InventoryClientFallback implements InventoryClient {

    @Override
    public Boolean check(Long productId, int quantity) {
        return null;
    }

    @Override
    public ReserveResponse reserve(ReserveRequest request) {
        return new ReserveResponse("UNAVAILABLE");
    }
}
