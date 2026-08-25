package com.jforce.productmanagement.service;

import com.jforce.productmanagement.dto.ProductDto;
import com.jforce.productmanagement.entity.Product;
import com.jforce.productmanagement.exception.ResourceNotFoundException;
import com.jforce.productmanagement.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(ProductDto productDto) {

        Product product = new Product();

        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());

        if (productDto.getEnabled() == null) {
            product.setEnabled(true);
        } else {
            product.setEnabled(productDto.getEnabled());
        }

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, ProductDto productDto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"
                        ));

        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());

        if (productDto.getEnabled() != null) {
            product.setEnabled(productDto.getEnabled());
        }

        return productRepository.save(product);
    }

    public Product getProductById(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"
                        ));
    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    public List<Product> getEnabledProducts() {

        return productRepository.findByEnabledTrue();
    }

    public void enableDisableProduct(Long id, boolean enabled) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product with id " + id + " not found"
                        ));

        product.setEnabled(enabled);

        productRepository.save(product);
    }
}