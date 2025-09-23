package ru.projects.filmorate.storage;

import ru.projects.filmorate.model.Film;

import java.util.HashMap;

public interface FilmStorage {
    Film createFilm(Film film);
    Film updateFilms(Film updateFilm, long id);
}
