package ru.projects.filmorate.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.projects.filmorate.controllers.FilmController;
import ru.projects.filmorate.controllers.UserController;

import java.util.Map;

@RestControllerAdvice
public class ErrorHandler {
    Logger log = LoggerFactory.getLogger(ErrorHandler.class);
    @ExceptionHandler()
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidationException(ValidationException e) {
        log.warn("Validation error: {} - {}", e.getFieldName(), e.getMessage());
        return Map.of("error", e.getMessage(),
                "field", e.getFieldName(),
                "status", HttpStatus.BAD_REQUEST.value());
    }
}
