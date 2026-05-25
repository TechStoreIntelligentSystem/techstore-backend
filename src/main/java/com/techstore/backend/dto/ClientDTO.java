package com.techstore.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ClientDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String documentNumber;
    private String documentType;
    private String phone;
    private String clientType;
    private String status;
}