package com.techstore.backend.service;

import com.techstore.backend.dto.PaymentDTO;
import com.techstore.backend.entity.Payment;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    private PaymentDTO toDTO(Payment p) {
        return PaymentDTO.builder()
                .id(p.getId())
                .amount(p.getAmount())
                .transactionNumber(p.getTransactionNumber())
                .status(p.getStatus())
                .build();
    }

    public List<PaymentDTO> getAll() {
        return paymentRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PaymentDTO getById(Long id) {
        Payment p = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con id: " + id));
        return toDTO(p);
    }

    public PaymentDTO save(PaymentDTO dto) {
        Payment payment = Payment.builder()
                .amount(dto.getAmount())
                .transactionNumber(dto.getTransactionNumber())
                .status(dto.getStatus())
                .build();
        return toDTO(paymentRepository.save(payment));
    }

    public void delete(Long id) {
        paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago no encontrado con id: " + id));
        paymentRepository.deleteById(id);
    }
}