package fr.insa.ecommerce.customer.mapper;

import org.springframework.stereotype.Component;

import fr.insa.ecommerce.customer.dto.CustomerRequest;
import fr.insa.ecommerce.customer.dto.CustomerResponse;
import fr.insa.ecommerce.customer.entity.Customer;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequest request) {
        return Customer.builder().name(request.name()).email(request.email()).build();
    }

    public void updateEntity(Customer customer, CustomerRequest request) {
        customer.setName(request.name());
        customer.setEmail(request.email());
    }

    public CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail());
    }
}
