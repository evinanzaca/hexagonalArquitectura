package com.example.hexagonalarchitecture.domain.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;


public class Product {
    private final UUID id;
    private final String nombre;
    private final BigDecimal precio;
    public Product(UUID id, String nombre, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }


    public BigDecimal getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public UUID getId() {
        return id;
    }
}
