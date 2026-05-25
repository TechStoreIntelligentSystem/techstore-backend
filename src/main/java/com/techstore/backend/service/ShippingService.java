package com.techstore.backend.service;

import com.techstore.backend.dto.ShippingDTO;
import com.techstore.backend.entity.Shipping;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.ShippingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShippingService {

    private final ShippingRepository shippingRepository;

    public List<ShippingDTO> getAll() {
        return shippingRepository.findAll().stream()
                .map(s -> ShippingDTO.builder().id(s.getId()).carrier(s.getCarrier())
                        .trackingNumber(s.getTrackingNumber()).status(s.getStatus()).build())
                .collect(Collectors.toList());
    }

    public ShippingDTO getById(Long id) {
        Shipping s = shippingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Envío no encontrado con id: " + id));
        return ShippingDTO.builder().id(s.getId()).carrier(s.getCarrier())
                .trackingNumber(s.getTrackingNumber()).status(s.getStatus()).build();
    }

    public ShippingDTO save(ShippingDTO dto) {
        Shipping shipping = Shipping.builder().carrier(dto.getCarrier())
                .trackingNumber(dto.getTrackingNumber()).status(dto.getStatus()).build();
        Shipping saved = shippingRepository.save(shipping);
        return ShippingDTO.builder().id(saved.getId()).carrier(saved.getCarrier())
                .trackingNumber(saved.getTrackingNumber()).status(saved.getStatus()).build();
    }

    public void delete(Long id) {
        shippingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Envío no encontrado con id: " + id));
        shippingRepository.deleteById(id);
    }
}