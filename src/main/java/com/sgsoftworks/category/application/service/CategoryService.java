package com.sgsoftworks.category.application.service;

import com.sgsoftworks.category.application.dto.CategoryDTO;
import com.sgsoftworks.category.application.dto.CategoryModelMapper;
import com.sgsoftworks.category.application.dto.CategoryRequest;
import com.sgsoftworks.category.application.usecases.CategoryUseCase;
import com.sgsoftworks.category.domain.exceptions.CategoryAlreadyExistsException;
import com.sgsoftworks.category.domain.exceptions.CategoryByIdNotFoundException;
import com.sgsoftworks.category.domain.model.Category;
import com.sgsoftworks.category.domain.port.out.CategoryRepositoryPort;
import com.sgsoftworks.dish.application.dto.DishModelMapper;
import com.sgsoftworks.dish.domain.exceptions.DishByIdNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryService implements CategoryUseCase {

    private final CategoryRepositoryPort categoryRepositoryPort;

    @Override
    public List<CategoryDTO> findAll() {
        return categoryRepositoryPort.findAll().stream()
                .map(CategoryModelMapper::modelToDTO)
                .toList();
    }

    @Override
    public CategoryDTO findById(UUID id) {
        return categoryRepositoryPort.findById(id)
                .map(CategoryModelMapper::modelToDTO)
                .orElseThrow(CategoryByIdNotFoundException::new);
    }

    @Override
    public CategoryDTO save(CategoryRequest request) {

        if (categoryRepositoryPort.existsByName(request.getName())) {
            throw new CategoryAlreadyExistsException(request.getName());
        }

        Category category = CategoryModelMapper.requestToModel(request);

        Category saved = categoryRepositoryPort.save(category);

        return CategoryModelMapper.modelToDTO(saved);
    }

    @Override
    @Transactional
    public CategoryDTO update(UUID id, CategoryRequest request) {

        Category existingCategory = categoryRepositoryPort.findById(id)
                .orElseThrow(CategoryByIdNotFoundException::new);

        Category category = CategoryModelMapper.requestToModel(request);

        category.setId(existingCategory.getId());

        Category updatedCategory = categoryRepositoryPort.save(category);

        return CategoryModelMapper.modelToDTO(updatedCategory);
    }

}
