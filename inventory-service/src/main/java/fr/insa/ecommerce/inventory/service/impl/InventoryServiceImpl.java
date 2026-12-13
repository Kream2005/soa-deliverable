package fr.insa.ecommerce.inventory.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.insa.ecommerce.inventory.dto.ProductRequest;
import fr.insa.ecommerce.inventory.dto.ProductResponse;
import fr.insa.ecommerce.inventory.dto.ReserveRequest;
import fr.insa.ecommerce.inventory.dto.ReserveResponse;
import fr.insa.ecommerce.inventory.entity.Backorder;
import fr.insa.ecommerce.inventory.entity.Product;
import fr.insa.ecommerce.inventory.enums.ReservationResult;
import fr.insa.ecommerce.inventory.exception.ApiException;
import fr.insa.ecommerce.inventory.mapper.InventoryMapper;
import fr.insa.ecommerce.inventory.repository.BackorderRepository;
import fr.insa.ecommerce.inventory.repository.ProductRepository;
import fr.insa.ecommerce.inventory.service.BackorderService;
import fr.insa.ecommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;
    private final BackorderRepository backorderRepository;
    private final BackorderService backorderService;
    private final InventoryMapper mapper;

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        return mapper.toResponse(productRepository.save(mapper.toEntity(request)));
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = getOrThrow(id);
        mapper.updateEntity(product, request);
        return mapper.toResponse(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.delete(getOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse findProduct(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> findAllProducts() {
        return productRepository.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public ProductResponse addStock(Long id, int quantity) {
        if (quantity <= 0) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Quantity must be positive");
        }
        Product product = getOrThrow(id);
        product.setQuantity(product.getQuantity() + quantity);
        backorderService.fulfilWaiting();
        return mapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean checkStock(Long id, int quantity) {
        return productRepository.findById(id)
                .map(product -> product.getQuantity() >= quantity)
                .orElse(false);
    }

    @Override
    public ReserveResponse reserve(ReserveRequest request) {
        Product product = productRepository.findById(request.productId()).orElse(null);
        if (product == null) {
            return new ReserveResponse(ReservationResult.UNKNOWN_PRODUCT);
        }
        if (product.getQuantity() >= request.quantity()) {
            product.setQuantity(product.getQuantity() - request.quantity());
            return new ReserveResponse(ReservationResult.RESERVED);
        }
        backorderRepository.save(Backorder.builder()
                .orderId(request.orderId())
                .productId(request.productId())
                .quantity(request.quantity())
                .build());
        return new ReserveResponse(ReservationResult.BACKORDERED);
    }

    private Product getOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Product not found: " + id));
    }
}
