package com.example.hexagonalarchitecture.application.service;

import com.example.hexagonalarchitecture.domain.model.Product;
import com.example.hexagonalarchitecture.domain.port.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(String name, BigDecimal price) {
        Product product = new Product(UUID.randomUUID(), name, price);
        return repository.save(product);
    }

    public List<Product> listAll() {
        return repository.findAll();
    }

    public Optional<Product> getById(UUID id) {
        return repository.findById(id);
    }
    public void delete(UUID id) {repository.deleteById(id);}
}