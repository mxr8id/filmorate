package ru.projects.filmorate.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.projects.filmorate.storage.InMemoryFilmStorage;
import ru.projects.filmorate.storage.InMemoryUserStorage;

import java.util.*;

@Service
@RequiredArgsConstructor
public class FilmService {
    private final Map<Long, Set<Long>> FilmLikes = new HashMap<>();
    private final Map<Long, Set<Long>> UserLikesFilm = new HashMap<>();
    private final InMemoryFilmStorage InMemoryFilm;
    private final InMemoryUserStorage InMemoryUser;

    public boolean addLikeFilm(Long FilmId, Long UserId) {
        if (!isLocatedInStorage(FilmId, UserId)) {
            return false;
        }
        if (hasUserLikedFilm(FilmId, UserId)) {return false;}
        FilmLikes.computeIfAbsent(FilmId, key -> new HashSet<>()).add(UserId);
        UserLikesFilm.computeIfAbsent(UserId, key -> new HashSet<>()).add(UserId);
        return true;
    }

    private boolean isLocatedInStorage(Long FilmId, Long UserId) {
        return InMemoryFilm.getFilms().containsKey(FilmId) && InMemoryUser.getUsers().containsKey(UserId);
    }

    public boolean removeLikeFilm(Long FilmId, Long UserId) {
        if (hasUserLikedFilm(FilmId, UserId)) {
            FilmLikes.get(FilmId).remove(UserId);
            UserLikesFilm.get(UserId).remove(FilmId);
            return true;
        }
        return false;
    }

    public boolean hasUserLikedFilm(Long FilmId, Long UserId) {
        return FilmLikes.containsKey(FilmId) && FilmLikes.get(FilmId).contains(UserId);
    }

    public List<Long> getTop10Films() {
        return FilmLikes.entrySet().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getValue().size(), e1.getValue().size()))
                .limit(10)
                .map(Map.Entry::getKey)
                .toList();
    }

    public Integer getCountFilmLikes(Long FilmId) {
        return FilmLikes.getOrDefault(FilmId, Collections.emptySet()).size();
    }
}
