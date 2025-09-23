package ru.projects.filmorate.storage;

import ru.projects.filmorate.model.User;

import java.util.HashMap;
import java.util.HashSet;

public interface UserStorage {
    User createUser(User user);
    User updateUser(User updateUser, long id);
}
