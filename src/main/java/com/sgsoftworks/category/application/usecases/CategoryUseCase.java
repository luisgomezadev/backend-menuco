package com.sgsoftworks.category.application.usecases;

import com.sgsoftworks.category.application.dto.CategoryDTO;
import com.sgsoftworks.category.application.dto.CategoryRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryUseCase {

    List<CategoryDTO> findAll();

    CategoryDTO findById(UUID id);

    CategoryDTO save(CategoryRequest request);

    CategoryDTO update(UUID id, CategoryRequest request);

}
