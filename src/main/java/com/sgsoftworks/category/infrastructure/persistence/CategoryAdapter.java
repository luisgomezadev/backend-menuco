package com.sgsoftworks.category.infrastructure.persistence;

import com.sgsoftworks.category.domain.model.Category;
import com.sgsoftworks.category.domain.port.out.CategoryRepositoryPort;
import com.sgsoftworks.category.infrastructure.persistence.entity.CategoryEntity;
import com.sgsoftworks.category.infrastructure.persistence.mapper.CategoryDboMapper;
import com.sgsoftworks.category.infrastructure.persistence.repository.CategoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CategoryAdapter implements CategoryRepositoryPort {

    private final CategoryJpaRepository repository;

    @Override
    public List<Category> findAll() {
        return repository.findAll().stream()
                .map(CategoryDboMapper::dboToModel)
                .toList();
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return repository.findById(id).map(CategoryDboMapper::dboToModel);
    }

    @Override
    public Category save(Category category) {
        CategoryEntity categoryEntity = repository.save(CategoryDboMapper.modelToDbo(category));
        return CategoryDboMapper.dboToModel(categoryEntity);
    }

    @Override
    public boolean existsByName(String categoryName) {
        return repository.existsByName(categoryName);
    }
}
