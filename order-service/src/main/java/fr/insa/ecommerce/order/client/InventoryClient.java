package fr.insa.ecommerce.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import fr.insa.ecommerce.order.client.fallback.InventoryClientFallback;
import fr.insa.ecommerce.order.dto.ReserveRequest;
import fr.insa.ecommerce.order.dto.ReserveResponse;

@FeignClient(name = "inventory-service", fallback = InventoryClientFallback.class)
public interface InventoryClient {

    @GetMapping("/inventory/products/{id}/check")
    Boolean check(@PathVariable("id") Long productId, @RequestParam("quantity") int quantity);

    @PostMapping("/inventory/reserve")
    ReserveResponse reserve(@RequestBody ReserveRequest request);
}
