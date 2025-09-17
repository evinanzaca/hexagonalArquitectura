package com.example.hexagonalarchitecture.domain.port;

import com.example.hexagonalarchitecture.adapters.outbound.ProductEntity;
import com.example.hexagonalarchitecture.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository {
    Product save(Product product);
    List<Product> findAll();
    Optional<Product> findById(UUID id);
    void deleteById(UUID id);
}
