package com.techstore.backend.service;

import com.techstore.backend.dto.OrderDTO;
import com.techstore.backend.entity.Order;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public List<OrderDTO> getAll() {
        return orderRepository.findAll().stream()
                .map(o -> OrderDTO.builder().id(o.getId())
                        .orderDate(o.getOrderDate()).total(o.getTotal()).build())
                .collect(Collectors.toList());
    }

    public OrderDTO getById(Long id) {
        Order o = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));
        return OrderDTO.builder().id(o.getId())
                .orderDate(o.getOrderDate()).total(o.getTotal()).build();
    }

    public OrderDTO save(OrderDTO dto) {
        Order order = Order.builder()
                .orderDate(dto.getOrderDate()).total(dto.getTotal()).build();
        Order saved = orderRepository.save(order);
        return OrderDTO.builder().id(saved.getId())
                .orderDate(saved.getOrderDate()).total(saved.getTotal()).build();
    }

    public void delete(Long id) {
        orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));
        orderRepository.deleteById(id);
    }
}