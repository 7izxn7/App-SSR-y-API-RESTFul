package com.martinez.tienda.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity 
public class Product {

    @ManyToOne
    @JoinColumn(name="brand_id", nullable=false)
    private Brand brand;

    @ManyToMany
    @JoinTable(
        name="product_tag",
        joinColumns = @JoinColumn(name="product_id"),
        inverseJoinColumns=@JoinColumn(name="tag_id")
    )
    private List<Tag> tags = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name="category_id", nullable=false)
    private Category category;

    @OneToMany(mappedBy="product")
    private List<OrderItem> orderItems = new ArrayList<>();

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    @NotBlank
    private String name;

    private String description;

    @Column(nullable=false, precision=10, scale=2)
    @DecimalMin("0.0")
    private BigDecimal price;

    @Column(nullable=false)
    @Min(0)
    private Integer stock;
}
