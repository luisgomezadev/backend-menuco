package com.sgsoftworks.dish.infrastructure.persistence.repository;

import com.sgsoftworks.dish.infrastructure.persistence.entity.DishEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;
import java.util.UUID;

public interface DishJpaRepository extends JpaRepository<DishEntity, UUID>, JpaSpecificationExecutor<DishEntity> {
    boolean existsByName(String name);
    Optional<DishEntity> findByName(String name);
}
