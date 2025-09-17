package ru.projects.filmorate.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.projects.filmorate.model.User;
import ru.projects.filmorate.model.UserValidator;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class UserService {
    private HashSet<User> users = new HashSet<>();
    private final UserValidator userValidator;

    public User createUser(User user) {
        userValidator.validateUser(user);
        if (user.getName() == null) {
            user.setName(user.getLogin());
        }
        users.add(user);
        return user;
    }

    public User updateUser(User updateUser,int id) {
        userValidator.validateUser(updateUser);
        for (User user : users) {
            if (updateUser.getId() == id) {
                user.setName(updateUser.getName());
                user.setBirthday(updateUser.getBirthday());
                user.setEmail(updateUser.getEmail());
                user.setLogin(updateUser.getLogin());
            }
        }
        return updateUser;
    }

    public HashSet<User> getAllUsers() {
        return users;
    }
}