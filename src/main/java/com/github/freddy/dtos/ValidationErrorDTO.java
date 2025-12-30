package com.github.freddy.dtos;

import com.github.freddy.exceptions.FieldMessage;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ValidationErrorDTO {

    private LocalDateTime timestamp;
    private Integer status;
    private String error;
    private String path;

    private List<FieldMessage> fieldErrors = new ArrayList<>();

    public ValidationErrorDTO() {
    }

    public ValidationErrorDTO(LocalDateTime timestamp, Integer status, String error, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.path = path;
    }

    public void addError(String field, String message) {
        fieldErrors.add(new FieldMessage(field, message));
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public List<FieldMessage> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(List<FieldMessage> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
}
