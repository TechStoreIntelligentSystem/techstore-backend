package com.techstore.backend.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InventoryDTO {
    private Long id;
    private Integer quantity;
    private Integer reservedQuantity;
}