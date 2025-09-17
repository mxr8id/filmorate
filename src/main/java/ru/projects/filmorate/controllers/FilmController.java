package ru.projects.filmorate.controllers;

import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.projects.filmorate.model.Film;
import ru.projects.filmorate.model.FilmValidator;
import ru.projects.filmorate.model.User;
import ru.projects.filmorate.service.FilmService;

import java.time.LocalDate;
import java.util.HashSet;

@RestController
@RequestMapping("/film")
public class FilmController {
    private static final Logger log = LoggerFactory.getLogger(FilmController.class);
    private FilmService filmService;

    @Autowired
    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @PostMapping("/createFilm")
    public Film createFilm(@RequestBody Film film) {
        log.info("qwe");
        return filmService.createFilm(film);
    }

    @PutMapping("/updateFilm/{id}")
    public Film updateFilms(@RequestBody Film updateFilm, @PathVariable int id) {
        log.info("qwe");
        return filmService.updateFilms(updateFilm, id);
    }

    @GetMapping("/allFilms")
    public HashSet<Film> getAllFilms() {
        return filmService.getAllFilms();
    }
}
