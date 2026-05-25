package com.techstore.backend.controller;

import com.techstore.backend.dto.ShippingDTO;
import com.techstore.backend.service.ShippingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipping")
@RequiredArgsConstructor
public class ShippingController {

    private final ShippingService shippingService;

    @GetMapping
    public ResponseEntity<List<ShippingDTO>> getAll() {
        return ResponseEntity.ok(shippingService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShippingDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(shippingService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ShippingDTO> create(@RequestBody ShippingDTO dto) {
        return ResponseEntity.ok(shippingService.save(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        shippingService.delete(id);
        return ResponseEntity.noContent().build();
    }
}