package fr.insa.ecommerce.inventory.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.insa.ecommerce.inventory.entity.Backorder;
import fr.insa.ecommerce.inventory.enums.BackorderStatus;

public interface BackorderRepository extends JpaRepository<Backorder, Long> {

    List<Backorder> findByStatusOrderByIdAsc(BackorderStatus status);
}
