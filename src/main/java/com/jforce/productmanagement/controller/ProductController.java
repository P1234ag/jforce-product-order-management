package com.jforce.productmanagement.controller;

import com.jforce.productmanagement.dto.ProductDto;
import com.jforce.productmanagement.entity.Product;
import com.jforce.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(
            @Valid @RequestBody ProductDto productDto) {

        Product product = productService.addProduct(productDto);

        return new ResponseEntity<>(
                product,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDto productDto) {

        Product product = productService.updateProduct(id, productDto);

        return ResponseEntity.ok(product);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(
            @PathVariable Long id) {

        Product product = productService.getProductById(id);

        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }

    @GetMapping("/enabled")
    public ResponseEntity<List<Product>> getEnabledProducts() {

        return ResponseEntity.ok(
                productService.getEnabledProducts()
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<String> enableDisableProduct(
            @PathVariable Long id,
            @RequestParam boolean enabled) {

        productService.enableDisableProduct(id, enabled);

        return ResponseEntity.ok(
                "Product status updated successfully"
        );
    }
}