package com.example.hexagonaldemo.domain.ports.primary;

import com.example.hexagonaldemo.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductService {
    Product createProduct(Product product);
    Optional<Product> getProductById(UUID id);
    List<Product> getAllProducts();
    Product updateProduct(Product product);
    void deleteProduct(UUID id);
}