package com.example.hexagonaldemo.infrastructure.config;

import com.example.hexagonaldemo.domain.model.Product;
import com.example.hexagonaldemo.domain.ports.primary.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.UUID;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final ProductService productService;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Crear algunos productos de ejemplo
            Product product1 = Product.builder()
                    .id(UUID.randomUUID())
                    .name("Smartphone XYZ")
                    .description("Un smartphone de última generación")
                    .price(new BigDecimal("599.99"))
                    .build();

            Product product2 = Product.builder()
                    .id(UUID.randomUUID())
                    .name("Laptop ABC")
                    .description("Laptop potente para profesionales")
                    .price(new BigDecimal("1299.99"))
                    .build();

            Product product3 = Product.builder()
                    .id(UUID.randomUUID())
                    .name("Tablet 123")
                    .description("Tablet ligera y versátil")
                    .price(new BigDecimal("399.99"))
                    .build();

            // Guardar los productos en la base de datos
            productService.createProduct(product1);
            productService.createProduct(product2);
            productService.createProduct(product3);

            System.out.println("Datos de ejemplo inicializados correctamente");
        };
    }
}