package fr.insa.ecommerce.order.client.fallback;

import org.springframework.stereotype.Component;

import fr.insa.ecommerce.order.client.CustomerClient;

@Component
public class CustomerClientFallback implements CustomerClient {

    @Override
    public Boolean exists(Long id) {
        return null;
    }
}
