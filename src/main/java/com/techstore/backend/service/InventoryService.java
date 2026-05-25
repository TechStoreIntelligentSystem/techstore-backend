package com.techstore.backend.service;

import com.techstore.backend.dto.InventoryDTO;
import com.techstore.backend.entity.Inventory;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    private InventoryDTO toDTO(Inventory i) {
        return InventoryDTO.builder()
                .id(i.getId())
                .quantity(i.getQuantity())
                .reservedQuantity(i.getReservedQuantity())
                .build();
    }

    public List<InventoryDTO> getAll() {
        return inventoryRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public InventoryDTO getById(Long id) {
        Inventory i = inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventario no encontrado con id: " + id));
        return toDTO(i);
    }

    public InventoryDTO save(InventoryDTO dto) {
        Inventory inventory = Inventory.builder()
                .quantity(dto.getQuantity())
                .reservedQuantity(dto.getReservedQuantity())
                .build();
        return toDTO(inventoryRepository.save(inventory));
    }

    public InventoryDTO update(Long id, InventoryDTO dto) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventario no encontrado con id: " + id));
        inventory.setQuantity(dto.getQuantity());
        inventory.setReservedQuantity(dto.getReservedQuantity());
        return toDTO(inventoryRepository.save(inventory));
    }

    public void delete(Long id) {
        inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inventario no encontrado con id: " + id));
        inventoryRepository.deleteById(id);
    }
}