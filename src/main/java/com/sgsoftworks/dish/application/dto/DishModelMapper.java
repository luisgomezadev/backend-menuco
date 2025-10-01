package com.sgsoftworks.dish.application.dto;

import com.sgsoftworks.category.application.dto.CategoryModelMapper;
import com.sgsoftworks.dish.domain.model.Dish;

public class DishModelMapper {

    public static Dish dtoToModel(DishDTO dto) {
        if (dto == null) return null;

        Dish model = new Dish();

        model.setId(dto.getId());
        model.setName(dto.getName());
        model.setDescription(dto.getDescription());
        model.setPrice(dto.getPrice());
        model.setDiscount(dto.getDiscount());
        model.setImageUrl(dto.getImageUrl());
        model.setActive(dto.getActive());
        model.setCategory(CategoryModelMapper.dtoToModel(dto.getCategory()));

        return model;
    }

    public static DishDTO modelToDto(Dish model) {
        if (model == null) return null;

        DishDTO dto = new DishDTO();

        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setDescription(model.getDescription());
        dto.setPrice(model.getPrice());
        dto.setDiscount(model.getDiscount());
        dto.setImageUrl(model.getImageUrl());
        dto.setActive(model.getActive());
        dto.setCategory(CategoryModelMapper.modelToDTO(model.getCategory()));

        return dto;
    }

    public static Dish requestToModel(DishRequest request) {
        if (request == null) return null;

        Dish model = new Dish();

        model.setName(request.getName());
        model.setDescription(request.getDescription());
        model.setPrice(request.getPrice());
        model.setDiscount(request.getDiscount());
        model.setImageUrl(request.getImageUrl());
        model.setActive(request.getActive());

        return model;

    }

}
