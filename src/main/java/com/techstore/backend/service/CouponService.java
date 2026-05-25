package com.techstore.backend.service;

import com.techstore.backend.dto.CouponDTO;
import com.techstore.backend.entity.Coupon;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    private CouponDTO toDTO(Coupon c) {
        return CouponDTO.builder()
                .id(c.getId())
                .code(c.getCode())
                .discount(c.getDiscount())
                .status(c.getActive())
                .build();
    }

    public List<CouponDTO> getAll() {
        return couponRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CouponDTO save(CouponDTO dto) {
        Coupon coupon = Coupon.builder()
                .code(dto.getCode())
                .discount(dto.getDiscount())
                .active(dto.getStatus())
                .build();
        return toDTO(couponRepository.save(coupon));
    }

    public void delete(Long id) {
        couponRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cupón no encontrado con id: " + id));
        couponRepository.deleteById(id);
    }
}