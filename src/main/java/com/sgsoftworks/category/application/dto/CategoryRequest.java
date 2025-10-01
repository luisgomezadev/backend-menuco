package com.sgsoftworks.category.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CategoryRequest {

    @NotBlank(message = "El nombre de la categoría es requerido")
    @Size(min = 3, max = 50, message = "El nombre de la categoría debe tener entre 3 y 50 caracteres")
    private String name;

    @Size(max = 100, message = "La descripción de la categoría debe tener máximo 100 caracteres")
    private String description;

    @NotNull(message = "El estado activo/inactivo es requerido")
    private Boolean active;

}
