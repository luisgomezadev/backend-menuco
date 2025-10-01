package com.sgsoftworks.dish.infrastructure.persistence.entity;

import com.sgsoftworks.category.infrastructure.persistence.entity.CategoryEntity;
import com.sgsoftworks.utils.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "dish")
@NoArgsConstructor
@Getter
@Setter
public class DishEntity extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer discount;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(nullable = false)
    private Boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryEntity category;

}
