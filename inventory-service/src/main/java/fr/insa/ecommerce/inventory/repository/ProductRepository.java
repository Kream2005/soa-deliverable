package fr.insa.ecommerce.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.insa.ecommerce.inventory.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
