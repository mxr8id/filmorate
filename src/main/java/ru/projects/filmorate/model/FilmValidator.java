package ru.projects.filmorate.model;

import org.springframework.stereotype.Component;
import ru.projects.filmorate.exceptions.ValidationException;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
public class FilmValidator {
    private static final int MAX_LENGTH_DESCRIPTION = 200;
    private static final LocalDate MIN_DATE = LocalDate.of(1895, 12, 28);

    public void validateFilm(Film film) {
        nameCheck(film.getName());
        descriptionCheck(film.getDescription());
        durationCheck(film.getDuration());
        dateRealizeCheck(film.getReleaseDate());
    }
    private void nameCheck(String name) {
        if (name == null) {
            throw new ValidationException("name not is null", "name");
        }
    }

    private void descriptionCheck(String description) {
        if (description.length() > MAX_LENGTH_DESCRIPTION) {
            throw new ValidationException("Max size description = 200 symbols", "description");
        }
    }

    private void dateRealizeCheck(LocalDate date) {
        if (date.isBefore(MIN_DATE)) {
            throw new ValidationException("Date cant is before 1895 year", date.format(DateTimeFormatter.BASIC_ISO_DATE));
        }
    }

    private void durationCheck(Duration duration) {
        if (duration.isNegative()) {
            throw new ValidationException("duration < 0", duration.toString());
        }
    }
}
