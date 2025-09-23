package ru.projects.filmorate.controllers;

import lombok.RequiredArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import ru.projects.filmorate.model.Film;
import ru.projects.filmorate.service.FilmService;
import ru.projects.filmorate.storage.InMemoryFilmStorage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/film")
@RequiredArgsConstructor
public class FilmController {
    private static final Logger log = LoggerFactory.getLogger(FilmController.class);
    private final InMemoryFilmStorage inMemoryFilmStorage;
    private final FilmService filmService;

    @PostMapping("/createFilm")
    public Film createFilm(@RequestBody Film film) {
        log.info("qwe");
        return inMemoryFilmStorage.createFilm(film);
    }

    @PutMapping("/updateFilm/{id}")
    public Film updateFilms(@RequestBody Film updateFilm, @PathVariable int id) {
        log.info("qwe");
        return inMemoryFilmStorage.updateFilms(updateFilm, id);
    }

    @GetMapping("/allFilms")
    public HashMap<Long, Film> getAllFilms() {
        return inMemoryFilmStorage.getFilms();
    }

    @PutMapping("/film/{id}/like/{userId}")
    public boolean LikeFilm(@PathVariable Long id, @PathVariable Long userId) {
        log.info("You've been liked");
        return filmService.addLikeFilm(id, userId);
    }

    @DeleteMapping("/{id}/like/{userId}")
    public boolean removeLike(@PathVariable Long id, @PathVariable Long userId) {
        log.info("You remove like");
        return filmService.removeLikeFilm(id, userId);
    }

    @GetMapping("/popular")
    public List<Long> Top10Films(@RequestParam int count) {
        log.info("top 10 films");
        return filmService.getTop10Films();
    }
}
