package com.sgsoftworks.dish.domain.port.out;

import com.sgsoftworks.dish.application.dto.DishFilter;
import com.sgsoftworks.dish.domain.model.Dish;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface DishRepositoryPort {

    Page<Dish> getDishes(DishFilter filter, Pageable pageable);

    Optional<Dish> findById(UUID dishId);

    Optional<Dish> findByName(String name);

    Dish save(Dish dish);

    boolean existsByName(String dishName);

}
