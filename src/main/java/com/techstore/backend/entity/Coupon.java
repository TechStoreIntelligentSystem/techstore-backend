package com.techstore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "coupon")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_coupon")
    private Long id;

    @Column(name = "code")
    private String code;

    @Column(name = "value")
    private Double discount;

    @Column(name = "status", columnDefinition = "product_status")
    private String active;
}