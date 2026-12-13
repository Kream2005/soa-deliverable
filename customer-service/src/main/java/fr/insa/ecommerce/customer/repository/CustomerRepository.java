package fr.insa.ecommerce.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.insa.ecommerce.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);
}
