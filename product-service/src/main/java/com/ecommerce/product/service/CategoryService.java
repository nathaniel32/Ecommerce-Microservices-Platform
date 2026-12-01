
package com.ecommerce.product.service;

import com.ecommerce.product.dto.*;
import com.ecommerce.product.entity.Category;
import com.ecommerce.product.repository.CategoryRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<CategoryResponse> findAll() {
        return repository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    public CategoryResponse findById(Long id) {
        return toResponse(getCategory(id));
    }

    public CategoryResponse create(CategoryRequest request) {
        Category category = new Category();
        updateEntity(category, request);
        return toResponse(repository.save(category));
    }

    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = getCategory(id);

        if (request.parentId() != null &&
            request.parentId().equals(id)) {
            throw new IllegalArgumentException(
                "Category cannot be its own parent"
            );
        }

        updateEntity(category, request);

        return toResponse(repository.save(category));
    }

    public void delete(Long id) {
        Category category = getCategory(id);
        repository.delete(category);
    }

    private Category getCategory(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Category not found: " + id)
            );
    }

    private void updateEntity(
        Category category,
        CategoryRequest request
    ) {
        if (request.name() == null ||
            request.name().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        category.setName(request.name());

        if (request.status() != null) {
            category.setStatus(
                Category.CategoryStatus.valueOf(
                    request.status().toUpperCase()
                )
            );
        }

        if (request.parentId() == null) {
            category.setParent(null);
        } else {
            if (request.parentId().equals(category.getId())) {
                throw new IllegalArgumentException(
                    "Category cannot be its own parent"
                );
            }
            category.setParent(getCategory(request.parentId()));
        }
    }

    private CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
            category.getId(),
            category.getName(),
            category.getParent() != null
                ? category.getParent().getId() : null,
            category.getStatus().name()
        );
    }
}