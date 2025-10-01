package com.sgsoftworks.category.domain.exceptions;

public class CategoryAlreadyExistsException extends RuntimeException {
    public CategoryAlreadyExistsException(String name) {
        super("Una categoría con nombre '" + name + "' ya existe.");
    }
}
