package com.techstore.backend.service;

import com.techstore.backend.dto.CategoryDTO;
import com.techstore.backend.entity.Category;
import com.techstore.backend.exception.ResourceNotFoundException;
import com.techstore.backend.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<CategoryDTO> getAll() {
        return categoryRepository.findAll().stream()
                .map(c -> CategoryDTO.builder().id(c.getId()).name(c.getName()).build())
                .collect(Collectors.toList());
    }

    public CategoryDTO save(CategoryDTO dto) {
        Category category = Category.builder().name(dto.getName()).build();
        Category saved = categoryRepository.save(category);
        return CategoryDTO.builder().id(saved.getId()).name(saved.getName()).build();
    }

    public void delete(Long id) {
        categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría no encontrada con id: " + id));
        categoryRepository.deleteById(id);
    }
}