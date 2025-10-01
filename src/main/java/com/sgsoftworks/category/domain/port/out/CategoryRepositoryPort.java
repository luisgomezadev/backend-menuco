package com.sgsoftworks.category.domain.port.out;

import com.sgsoftworks.category.domain.model.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepositoryPort {

    List<Category> findAll();

    Optional<Category> findById(UUID id);

    Category save(Category category);

    boolean existsByName(String categoryName);

}
