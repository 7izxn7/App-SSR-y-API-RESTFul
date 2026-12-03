package com.martinez.tienda.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity 
public class Product {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    @NotBlank
    private String name;

    @Column(nullable=true)
    private String description;

    @Column(nullable=false, precision=10, scale=2)
    @DecimalMin("0.0")
    private BigDecimal price;

    @Column(nullable=false)
    @Min(0)
    private Integer stock;
}
