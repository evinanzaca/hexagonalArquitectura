package com.example.hexagonalarchitecture.adapters.outbound;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringProductJpaRepository extends JpaRepository<ProductEntity, UUID> {}