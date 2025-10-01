package com.sgsoftworks.category.infrastructure.persistence.mapper;

import com.sgsoftworks.category.domain.model.Category;
import com.sgsoftworks.category.infrastructure.persistence.entity.CategoryEntity;

public class CategoryDboMapper {

    public static Category dboToModel(CategoryEntity entity) {
        if (entity == null) return null;

        Category model = new Category();

        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setDescription(entity.getDescription());
        model.setActive(entity.getActive());

        return model;
    }

    public static CategoryEntity modelToDbo(Category model) {
        if (model == null) return null;

        CategoryEntity entity = new CategoryEntity();

        entity.setId(model.getId());
        entity.setName(model.getName());
        entity.setDescription(model.getDescription());
        entity.setActive(model.getActive());

        return entity;
    }

}
