package ru.projects.filmorate.exceptions;

import lombok.Getter;

@Getter
public class ValidationException extends RuntimeException {
    private String fieldName;
    public ValidationException(String message, String fieldName) {
        super(message);
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}

