package fr.insa.ecommerce.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import fr.insa.ecommerce.order.client.fallback.CustomerClientFallback;

@FeignClient(name = "customer-service", fallback = CustomerClientFallback.class)
public interface CustomerClient {

    @GetMapping("/customers/{id}/exists")
    Boolean exists(@PathVariable("id") Long id);
}
