package com.techstore.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ShippingDTO {
    private Long id;
    private String carrier;
    private String trackingNumber;
    private String status;
}