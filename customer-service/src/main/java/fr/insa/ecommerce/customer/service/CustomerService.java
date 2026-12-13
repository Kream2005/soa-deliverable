package fr.insa.ecommerce.customer.service;

import java.util.List;

import fr.insa.ecommerce.customer.dto.CustomerRequest;
import fr.insa.ecommerce.customer.dto.CustomerResponse;

public interface CustomerService {

    CustomerResponse create(CustomerRequest request);

    CustomerResponse update(Long id, CustomerRequest request);

    void delete(Long id);

    CustomerResponse findById(Long id);

    List<CustomerResponse> findAll();

    boolean exists(Long id);
}
