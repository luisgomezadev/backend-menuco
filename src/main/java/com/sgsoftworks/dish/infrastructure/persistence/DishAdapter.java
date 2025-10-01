package com.sgsoftworks.dish.infrastructure.persistence;

import com.sgsoftworks.dish.application.dto.DishFilter;
import com.sgsoftworks.dish.domain.model.Dish;
import com.sgsoftworks.dish.domain.port.out.DishRepositoryPort;
import com.sgsoftworks.dish.infrastructure.persistence.entity.DishEntity;
import com.sgsoftworks.dish.infrastructure.persistence.mapper.DishDboMapper;
import com.sgsoftworks.dish.infrastructure.persistence.repository.DishJpaRepository;
import com.sgsoftworks.dish.infrastructure.persistence.specifications.DishSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DishAdapter implements DishRepositoryPort {

    private final DishJpaRepository repository;

    @Override
    public Page<Dish> getDishes(DishFilter filter, Pageable pageable) {
        Specification<DishEntity> spec = DishSpecification.isActive()
                .and(DishSpecification.hasName(filter.getName()))
                .and(DishSpecification.hasCategoryName(filter.getCategoryName()));
        return repository.findAll(spec, pageable)
                .map(DishDboMapper::dboToModel);
    }

    @Override
    public Optional<Dish> findById(UUID dishId) {
        return repository.findById(dishId).map(DishDboMapper::dboToModel);
    }

    @Override
    public Optional<Dish> findByName(String name) {
        return repository.findByName(name).map(DishDboMapper::dboToModel);
    }

    @Override
    public Dish save(Dish dish) {
        DishEntity entity = repository.save(DishDboMapper.modelToDbo(dish));
        return DishDboMapper.dboToModel(entity);
    }

    @Override
    public boolean existsByName(String dishName) {
        return repository.existsByName(dishName);
    }
}
