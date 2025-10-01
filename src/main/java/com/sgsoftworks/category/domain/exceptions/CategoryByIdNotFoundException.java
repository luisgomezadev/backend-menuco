package com.sgsoftworks.category.domain.exceptions;

public class CategoryByIdNotFoundException extends RuntimeException {
    public CategoryByIdNotFoundException() {
        super("No se pudo encontrar la categoría");
    }
}
