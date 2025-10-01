package com.sgsoftworks.dish.application.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DishRequest {

    @NotBlank(message = "El nombre del plato es requerido")
    @Size(min = 3, max = 50, message = "El nombre del plato debe tener entre 3 y 50 caracteres")
    private String name;

    @Size(max = 100, message = "La descripción del plato debe tener menos de 100 caracteres")
    private String description;

    @Positive(message = "El precio debe ser positivo")
    @NotNull(message = "El precio del plato es requerido")
    private BigDecimal price;

    @Min(value = 0, message = "El descuento debe ser mínimo 0")
    @Max(value = 100, message = "El descuento debe ser máximo 100")
    @NotNull(message = "El descuento es requerido")
    private Integer discount;

    private String imageUrl;

    @NotNull(message = "El estado activo/inactivo es requerido")
    private Boolean active;

    @NotNull(message = "El ID de la categoría es requerida")
    private UUID categoryId;
}
