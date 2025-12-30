package com.github.freddy.exceptions;

import com.github.freddy.dtos.ErrorResponseDTO;
import com.github.freddy.dtos.ValidationErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ControllerExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(ControllerExceptionHandler.class);

    // Validação de @Valid no @RequestBody
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> methodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;
        ValidationErrorDTO error = new ValidationErrorDTO(
                LocalDateTime.now(), status.value(), "Validation Error", request.getRequestURI());

        ex.getBindingResult().getFieldErrors()
                .forEach(f -> error.addError(f.getField(), f.getDefaultMessage()));

        log.warn("Validation error: {}", ex.getMessage());
        return ResponseEntity.status(status).body(error);
    }

    // Validação em parâmetros (@NotBlank, @Size, etc.)
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ValidationErrorDTO> handleConstraintViolation(
            ConstraintViolationException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_REQUEST;
        ValidationErrorDTO error = new ValidationErrorDTO(
                LocalDateTime.now(), status.value(), "Invalid request parameters", request.getRequestURI());

        ex.getConstraintViolations().forEach(violation ->
                error.addError(violation.getPropertyPath().toString(), violation.getMessage()));

        log.warn("Constraint violation on {}: {}", request.getRequestURI(), ex.getMessage());
        return ResponseEntity.status(status).body(error);
    }

    // Tipo errado em parâmetro (ex: UUID com string inválida)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex, HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_REQUEST;
        String message = String.format(
                "Invalid value '%s' for parameter '%s'. Expected type: %s",
                ex.getValue(), ex.getName(),
                ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "valid type");

        log.warn("Type mismatch: {}", message);
        return ResponseEntity.status(status)
                .body(buildErrorResponse(status, message, request));
    }

    // Recurso não encontrado
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> resourceNotFound(
            ResourceNotFoundException ex, HttpServletRequest request) {

        log.info("Resource not found: {}", ex.getMessage()); // info porque é esperado
        HttpStatus status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status)
                .body(buildErrorResponse(status, ex.getMessage(), request));
    }

    // Erro genérico (nunca exponhas stacktrace)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleUnexpected(
            Exception ex, HttpServletRequest request) {

        log.error("Unexpected error on {} {}", request.getMethod(), request.getRequestURI(), ex);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity.status(status)
                .body(buildErrorResponse(status, "An unexpected error occurred", request));
    }

    private ErrorResponseDTO buildErrorResponse(HttpStatus status, String message, HttpServletRequest request) {
        return new ErrorResponseDTO(LocalDateTime.now(), status.value(), message, request.getRequestURI());
    }
}