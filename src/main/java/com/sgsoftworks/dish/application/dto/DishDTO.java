package com.sgsoftworks.dish.application.dto;

import com.sgsoftworks.category.application.dto.CategoryDTO;
import com.sgsoftworks.category.domain.model.Category;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class DishDTO {

    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer discount;
    private String imageUrl;
    private Boolean active;
    private CategoryDTO category;

}
