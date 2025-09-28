package com.example.hexagonaldemo.infrastructure.adapters.primary.rest;

import com.example.hexagonaldemo.domain.ports.primary.ProductService;
import com.example.hexagonaldemo.infrastructure.adapters.primary.rest.dto.ProductDto;
import com.example.hexagonaldemo.infrastructure.adapters.primary.rest.mapper.ProductDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductDtoMapper productDtoMapper;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        var product = productDtoMapper.toDomain(productDto);
        var createdProduct = productService.createProduct(product);
        return new ResponseEntity<>(productDtoMapper.toDto(createdProduct), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable UUID id) {
        return productService.getProductById(id)
                .map(product -> ResponseEntity.ok(productDtoMapper.toDto(product)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        var products = productService.getAllProducts();
        var productDtos = products.stream()
                .map(productDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(productDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable UUID id, @RequestBody ProductDto productDto) {
        if (!id.equals(productDto.getId())) {
            return ResponseEntity.badRequest().build();
        }
        var product = productDtoMapper.toDomain(productDto);
        var updatedProduct = productService.updateProduct(product);
        return ResponseEntity.ok(productDtoMapper.toDto(updatedProduct));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}