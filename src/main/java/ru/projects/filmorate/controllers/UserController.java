package ru.projects.filmorate.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.projects.filmorate.model.User;
import ru.projects.filmorate.model.UserValidator;
import ru.projects.filmorate.service.UserService;

import java.util.HashSet;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/createUser")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PutMapping("/updateUser/{id}")
    public User updateUser(@RequestBody User updateUser, @PathVariable int id) {
        return userService.updateUser(updateUser, id);
    }

    @GetMapping("/allUsers")
    public HashSet<User> getAllUsers() {
        return userService.getAllUsers();
    }

}
