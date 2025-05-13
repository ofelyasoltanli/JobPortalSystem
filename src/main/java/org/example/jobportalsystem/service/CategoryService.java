package org.example.jobportalsystem.service;

import lombok.RequiredArgsConstructor;
import org.example.jobportalsystem.dto.request.CategoryRequest;
import org.example.jobportalsystem.dto.response.CategoryResponse;
import org.example.jobportalsystem.entity.Category;
import org.example.jobportalsystem.mapper.CategoryMapper;
import org.example.jobportalsystem.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryResponse creat (CategoryRequest categoryRequest) {
        Category category = categoryMapper.toEntity(categoryRequest);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    public CategoryResponse getById (Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    public List<CategoryResponse> getAll () {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse updateById (Long id, CategoryRequest categoryRequest) {
        Category category=categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found"));
        category.setCategoryName(categoryRequest.getCategoryName());
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }
}
