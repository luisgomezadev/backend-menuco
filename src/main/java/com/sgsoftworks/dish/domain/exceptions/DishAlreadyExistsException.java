package com.sgsoftworks.dish.domain.exceptions;

public class DishAlreadyExistsException extends RuntimeException {
    public DishAlreadyExistsException(String name) {
        super("Un plato con nombre '" + name + "' ya existe.");
    }
}
