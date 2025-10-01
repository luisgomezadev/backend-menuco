package com.sgsoftworks.utils.advice;

import com.sgsoftworks.category.domain.exceptions.CategoryAlreadyExistsException;
import com.sgsoftworks.category.domain.exceptions.CategoryByIdNotFoundException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.apache.http.auth.InvalidCredentialsException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.nio.file.AccessDeniedException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDateTime;
import java.util.Set;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // --- 400 BAD REQUEST ---
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler({
            CategoryAlreadyExistsException.class,
            SQLIntegrityConstraintViolationException.class,
            MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class,
            DataIntegrityViolationException.class,
    })
    public ErrorResponse handleBadRequest(RuntimeException ex) {
        return ErrorResponse.builder()
                .code(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    // --- 404 NOT FOUND ---
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler({
            CategoryByIdNotFoundException.class
    })
    public ErrorResponse handleNotFoundException(RuntimeException ex) {
        return ErrorResponse.builder()
                .code(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler()
    public ErrorResponse handleNotFound(NoResourceFoundException ex) {
        return ErrorResponse.builder()
                .code(HttpStatus.NOT_FOUND.value())
                .message("Recurso no encontrado")
                .timestamp(LocalDateTime.now())
                .build();
    }
    // --- 401 UNAUTHORIZED ---
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    @ExceptionHandler({
            InvalidCredentialsException.class
    })
    public ErrorResponse handleUnauthorized(RuntimeException ex) {
        return ErrorResponse.builder()
                .code(HttpStatus.UNAUTHORIZED.value())
                .message(ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    // --- 403 FORBIDDEN ---
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler({AccessDeniedException.class})
    public ErrorResponse handleAccessDenied(Exception ex) {
        return ErrorResponse.builder()
                .code(HttpStatus.FORBIDDEN.value())
                .message("Acceso denegado: " + ex.getMessage())
                .timestamp(LocalDateTime.now())
                .build();
    }

    // --- 400 BAD REQUEST: Errores de validación ---
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        BindingResult result = ex.getBindingResult();
        return ErrorResponse.builder()
                .code(HttpStatus.BAD_REQUEST.value())
                .message("Parámetros inválidos")
                .details(result.getFieldErrors()
                        .stream()
                        .map(DefaultMessageSourceResolvable::getDefaultMessage)
                        .toList())
                .timestamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public ErrorResponse handleConstraintViolation(ConstraintViolationException ex) {
        Set<ConstraintViolation<?>> violations = ex.getConstraintViolations();
        return ErrorResponse.builder()
                .code(HttpStatus.BAD_REQUEST.value())
                .message("Violación de restricción")
                .details(violations.stream()
                        .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                        .toList())
                .timestamp(LocalDateTime.now())
                .build();
    }


}
