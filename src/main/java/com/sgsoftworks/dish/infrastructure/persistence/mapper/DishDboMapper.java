package com.sgsoftworks.dish.infrastructure.persistence.mapper;

import com.sgsoftworks.category.infrastructure.persistence.mapper.CategoryDboMapper;
import com.sgsoftworks.dish.domain.model.Dish;
import com.sgsoftworks.dish.infrastructure.persistence.entity.DishEntity;

public class DishDboMapper {

    public static Dish dboToModel(DishEntity entity) {
        if (entity == null) return null;

        Dish model = new Dish();

        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setDescription(entity.getDescription());
        model.setPrice(entity.getPrice());
        model.setDiscount(entity.getDiscount());
        model.setImageUrl(entity.getImageUrl());
        model.setActive(entity.getActive());
        model.setCategory(CategoryDboMapper.dboToModel(entity.getCategory()));

        return model;
    }

    public static DishEntity modelToDbo(Dish model) {
        if (model == null) return null;

        DishEntity entity = new DishEntity();

        entity.setId(model.getId());
        entity.setName(model.getName());
        entity.setDescription(model.getDescription());
        entity.setPrice(model.getPrice());
        entity.setDiscount(model.getDiscount());
        entity.setImageUrl(model.getImageUrl());
        entity.setActive(model.getActive());
        entity.setCategory(CategoryDboMapper.modelToDbo(model.getCategory()));

        return entity;
    }

}
