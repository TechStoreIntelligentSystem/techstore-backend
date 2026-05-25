package com.techstore.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String codeSku;
    private String descriptionShort;
    private String status;
}