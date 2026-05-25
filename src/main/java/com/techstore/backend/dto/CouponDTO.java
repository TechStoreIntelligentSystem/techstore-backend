package com.techstore.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CouponDTO {
    private Long id;
    private String code;
    private Double discount;
    private String status;
}