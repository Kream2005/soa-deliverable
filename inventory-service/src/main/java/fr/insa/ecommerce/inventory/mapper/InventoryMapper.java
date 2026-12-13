package fr.insa.ecommerce.inventory.mapper;

import org.springframework.stereotype.Component;

import fr.insa.ecommerce.inventory.dto.BackorderResponse;
import fr.insa.ecommerce.inventory.dto.ProductRequest;
import fr.insa.ecommerce.inventory.dto.ProductResponse;
import fr.insa.ecommerce.inventory.entity.Backorder;
import fr.insa.ecommerce.inventory.entity.Product;

@Component
public class InventoryMapper {

    public Product toEntity(ProductRequest request) {
        return Product.builder().name(request.name()).quantity(request.quantity()).build();
    }

    public void updateEntity(Product product, ProductRequest request) {
        product.setName(request.name());
        product.setQuantity(request.quantity());
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getQuantity());
    }

    public BackorderResponse toResponse(Backorder backorder) {
        return new BackorderResponse(
                backorder.getId(),
                backorder.getOrderId(),
                backorder.getProductId(),
                backorder.getQuantity(),
                backorder.getStatus());
    }
}
