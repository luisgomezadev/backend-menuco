package com.sgsoftworks.category.application.dto;

import com.sgsoftworks.category.domain.model.Category;

public class CategoryModelMapper {

    public static Category dtoToModel(CategoryDTO dto) {
        if (dto == null) return null;

        Category model = new Category();

        model.setId(dto.getId());
        model.setName(dto.getName());
        model.setDescription(dto.getDescription());
        model.setActive(dto.getActive());

        return model;
    }

    public static CategoryDTO modelToDTO(Category model) {
        if (model == null) return null;

        CategoryDTO dto = new CategoryDTO();

        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setDescription(model.getDescription());
        dto.setActive(model.getActive());

        return dto;
    }

    public static Category requestToModel(CategoryRequest request) {
        if (request == null) return null;

        Category model = new Category();

        model.setName(request.getName());
        model.setDescription(request.getDescription());
        model.setActive(request.getActive());

        return model;
    }

}
