package com.tcct.toanchuc_order_asm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, length = 500)
    private String image;

    @Column(nullable = false)
    private Double priceOld;

    @Column(nullable = false)
    private Double priceNew;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(length = 20)
    private String rating;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer sold = 0;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer stock = 0;

    @Column(length = 50)
    private String ship;
}
