package fr.insa.ecommerce.inventory.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.ecommerce.inventory.dto.ProductRequest;
import fr.insa.ecommerce.inventory.dto.ProductResponse;
import fr.insa.ecommerce.inventory.dto.ReserveRequest;
import fr.insa.ecommerce.inventory.dto.ReserveResponse;
import fr.insa.ecommerce.inventory.service.BackorderService;
import fr.insa.ecommerce.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;
    private final BackorderService backorderService;

    @GetMapping("/products")
    public List<ProductResponse> findAll() {
        return inventoryService.findAllProducts();
    }

    @GetMapping("/products/{id}")
    public ProductResponse findOne(@PathVariable Long id) {
        return inventoryService.findProduct(id);
    }

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        return inventoryService.createProduct(request);
    }

    @PutMapping("/products/{id}")
    public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        return inventoryService.updateProduct(id, request);
    }

    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        inventoryService.deleteProduct(id);
    }

    @PostMapping("/products/{id}/add")
    public ProductResponse addStock(@PathVariable Long id, @RequestParam int quantity) {
        ProductResponse product = inventoryService.addStock(id, quantity);
        backorderService.notifyOrders();
        return product;
    }

    @GetMapping("/products/{id}/check")
    public boolean check(@PathVariable Long id, @RequestParam int quantity) {
        return inventoryService.checkStock(id, quantity);
    }

    @PostMapping("/reserve")
    public ReserveResponse reserve(@Valid @RequestBody ReserveRequest request) {
        return inventoryService.reserve(request);
    }
}
