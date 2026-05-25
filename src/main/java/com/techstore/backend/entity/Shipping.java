package com.techstore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "shipping")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Shipping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_shipping")
    private Long id;

    @Column(name = "carrier")
    private String carrier;

    @Column(name = "tracking_number")
    private String trackingNumber;

    @Column(name = "status", columnDefinition = "shipping_status")
    private String status;
}