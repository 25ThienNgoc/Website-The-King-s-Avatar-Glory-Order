package com.tcct.toanchuc_order_asm.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code; // mockhoa, huyhieu, ...

    @Column(nullable = false, length = 100)
    private String name; // Móc Khóa, Huy Hiệu, ...
}
