package com.techstore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "product")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price_base")
    private Double price;

    @Column(name = "code_sku")
    private String codeSku;

    @Column(name = "description_short")
    private String descriptionShort;

    @Column(name = "status", columnDefinition = "product_status")
    private String status;
}