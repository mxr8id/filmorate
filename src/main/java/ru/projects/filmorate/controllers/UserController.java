package ru.projects.filmorate.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.projects.filmorate.model.User;
import ru.projects.filmorate.service.FilmService;
import ru.projects.filmorate.service.UserService;
import ru.projects.filmorate.storage.InMemoryUserStorage;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final InMemoryUserStorage inMemoryUserStorage;
    private final UserService userService;

    @PostMapping("/createUser")
    public User createUser(@RequestBody User user) {
        return inMemoryUserStorage.createUser(user);
    }

    @PutMapping("/updateUser/{id}")
    public User updateUser(@RequestBody User updateUser, @PathVariable int id) {
        return inMemoryUserStorage.updateUser(updateUser, id);
    }

    @GetMapping("/allUsers")
    public HashMap<Long, User> getAllUsers() {
        return inMemoryUserStorage.getUsers();
    }

    @PutMapping("/{id}/friends/{friendId}")
    public boolean addToFriends(@PathVariable Long id, @PathVariable Long friendId) {
        return userService.addFriend(id, friendId);
    }

    @DeleteMapping("/{id}/friends/{friendId}")
    public boolean removeFromFriends(@PathVariable Long id, @PathVariable Long friendId) {
        return userService.removeFriends(id, friendId);
    }

    @GetMapping("/{id}/friends")
    public Set<Long>  getFriends(@PathVariable Long id) {
        return userService.getFriends(id);
    }

    @GetMapping("/{id}/friends/common/{otherId}")
    public  Set<Long> getCommonFriends(@PathVariable Long id, @PathVariable Long otherId) {
        return userService.getCommonFriends(id, otherId);
    }
}
