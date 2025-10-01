package com.sgsoftworks.dish.domain.exceptions;

public class DishByIdNotFoundException extends RuntimeException {
    public DishByIdNotFoundException() {
        super("No se pudo encontrar el plato");
    }
}
