package com.sgsoftworks.dish.infrastructure.persistence.specifications;

import com.sgsoftworks.category.infrastructure.persistence.entity.CategoryEntity;
import com.sgsoftworks.dish.infrastructure.persistence.entity.DishEntity;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class DishSpecification {
    public static Specification<DishEntity> hasName(String name) {
        return (root, query, cb) ->
                name == null ? null : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<DishEntity> hasCategoryName(String categoryName) {
        return (root, query, cb) -> {
            if (categoryName == null) return null;

            Join<DishEntity, CategoryEntity> categoryJoin = root.join("category");

            return cb.like(cb.lower(categoryJoin.get("name")), "%" + categoryName.toLowerCase() + "%");
        };
    }

    public static Specification<DishEntity> isActive() {
        return (root, query, cb) -> cb.equal(root.get("active"), true);
    }
}
