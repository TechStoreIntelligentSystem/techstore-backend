package com.techstore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payment_transaction")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_transaction")
    private Long id;

    @Column(name = "transaction_value")
    private Double amount;

    @Column(name = "transaction_number")
    private String transactionNumber;

    @Column(name = "status", columnDefinition = "payment_status")
    private String status;
}