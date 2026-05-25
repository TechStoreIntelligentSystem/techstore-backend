package com.techstore.backend.service;

import com.techstore.backend.dto.ProductDTO;
import com.techstore.backend.entity.Product;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private ProductDTO toDTO(Product p) {
        return ProductDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .price(p.getPrice())
                .codeSku(p.getCodeSku())
                .descriptionShort(p.getDescriptionShort())
                .status(p.getStatus())
                .build();
    }

    public List<ProductDTO> getAll() {
        return productRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO getById(Long id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        return toDTO(p);
    }

    public ProductDTO save(ProductDTO dto) {
        Product product = Product.builder()
                .name(dto.getName())
                .price(dto.getPrice())
                .codeSku(dto.getCodeSku())
                .descriptionShort(dto.getDescriptionShort())
                .status(dto.getStatus())
                .build();
        return toDTO(productRepository.save(product));
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setCodeSku(dto.getCodeSku());
        product.setDescriptionShort(dto.getDescriptionShort());
        product.setStatus(dto.getStatus());
        return toDTO(productRepository.save(product));
    }

    public void delete(Long id) {
        productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        productRepository.deleteById(id);
    }
}