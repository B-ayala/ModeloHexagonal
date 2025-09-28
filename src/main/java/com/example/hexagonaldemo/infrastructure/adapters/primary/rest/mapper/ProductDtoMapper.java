package com.example.hexagonaldemo.infrastructure.adapters.primary.rest.mapper;

import com.example.hexagonaldemo.domain.model.Product;
import com.example.hexagonaldemo.infrastructure.adapters.primary.rest.dto.ProductDto;
import org.springframework.stereotype.Component;

@Component
public class ProductDtoMapper {

    public ProductDto toDto(Product product) {
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
    }

    public Product toDomain(ProductDto dto) {
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .build();
    }
}