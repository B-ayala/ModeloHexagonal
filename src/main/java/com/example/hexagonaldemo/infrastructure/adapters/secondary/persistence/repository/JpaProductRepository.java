package com.example.hexagonaldemo.infrastructure.adapters.secondary.persistence.repository;

import com.example.hexagonaldemo.infrastructure.adapters.secondary.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaProductRepository extends JpaRepository<ProductEntity, UUID> {
}