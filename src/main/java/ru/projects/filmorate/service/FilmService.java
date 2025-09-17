package ru.projects.filmorate.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.projects.filmorate.model.Film;
import ru.projects.filmorate.model.FilmValidator;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class FilmService {
    private HashSet<Film> films = new HashSet<>();
    private final FilmValidator filmValidator;

    public Film createFilm(Film film) {
        filmValidator.validateFilm(film);
        films.add(film);
        return film;
    }

    public Film updateFilms(Film updateFilm, int id) {
        filmValidator.validateFilm(updateFilm);
        for (Film film : films) {
            if (updateFilm.getId() == id) {
                film.setName(updateFilm.getName());
                film.setDescription(updateFilm.getDescription());
                film.setReleaseDate(updateFilm.getReleaseDate());
                film.setDuration(updateFilm.getDuration());
            }
        }
        return updateFilm;
    }

    public HashSet<Film> getAllFilms() {
        return films;
    }
}
