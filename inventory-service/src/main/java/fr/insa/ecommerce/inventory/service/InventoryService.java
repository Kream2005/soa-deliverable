package fr.insa.ecommerce.inventory.service;

import java.util.List;

import fr.insa.ecommerce.inventory.dto.ProductRequest;
import fr.insa.ecommerce.inventory.dto.ProductResponse;
import fr.insa.ecommerce.inventory.dto.ReserveRequest;
import fr.insa.ecommerce.inventory.dto.ReserveResponse;

public interface InventoryService {

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long id, ProductRequest request);

    void deleteProduct(Long id);

    ProductResponse findProduct(Long id);

    List<ProductResponse> findAllProducts();

    ProductResponse addStock(Long id, int quantity);

    boolean checkStock(Long id, int quantity);

    ReserveResponse reserve(ReserveRequest request);
}
