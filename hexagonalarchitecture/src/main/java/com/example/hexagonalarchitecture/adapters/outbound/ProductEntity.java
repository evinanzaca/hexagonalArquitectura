package com.example.hexagonalarchitecture.adapters.outbound;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "product")
public class ProductEntity {

    @Id
    private UUID id;
    private String name;
    private BigDecimal price;

    public ProductEntity(UUID id, String nombre, BigDecimal precio) {
        this.id = id;
        this.name = nombre;
        this.price = precio;
    }

    public ProductEntity() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
