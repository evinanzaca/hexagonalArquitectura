package com.example.hexagonalarchitecture.adapters.outbound;

import com.example.hexagonalarchitecture.domain.model.Product;
import com.example.hexagonalarchitecture.domain.port.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class JpaProductRepository implements ProductRepository {
    private final SpringProductJpaRepository jpaRepo;

    public JpaProductRepository(SpringProductJpaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    public Product save(Product product) {
        ProductEntity entity = new ProductEntity(product.getId(), product.getNombre() , product.getPrecio());
        jpaRepo.save(entity);
        return product;
    }

    public List<Product> findAll() {
        return jpaRepo.findAll().stream()
                .map(e -> new Product(e.getId(), e.getName(), e.getPrice()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return jpaRepo.findById(id)
                .map(entity -> new Product(entity.getId(), entity.getName(), entity.getPrice()));
    }

    @Override
    public void deleteById(UUID id) {
        jpaRepo.deleteById(id);
    }
}