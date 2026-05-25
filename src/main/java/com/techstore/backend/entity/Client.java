package com.techstore.backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "client")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "document_number", unique = true, nullable = false)
    private String documentNumber;

    @Column(name = "document_type", columnDefinition = "document_type")
    private String documentType;

    @Column(name = "phone")
    private String phone;

    @Column(name = "client_type", columnDefinition = "client_type")
    private String clientType;

    @Column(name = "status", columnDefinition = "user_status")
    private String status;
}