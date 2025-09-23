package ru.projects.filmorate.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.projects.filmorate.exceptions.ValidationException;
import ru.projects.filmorate.storage.InMemoryUserStorage;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final Map<Long, Set<Long>> friends = new HashMap<>();
    private final InMemoryUserStorage InMemoryUser;

    public boolean addFriend(Long userId, Long friendId) {
        validateUsersExist(userId, friendId);
        friends.computeIfAbsent(userId, key -> new HashSet<>()).add(friendId);
        friends.computeIfAbsent(friendId, key -> new HashSet<>()).add(userId);
        return true;
    }

    private void validateUsersExist(Long... userIds) {
        for (Long userId : userIds) {
            if (!InMemoryUser.getUsers().containsKey(userId)) {
                throw new ValidationException("User with id " + userId + " not found", "userId");
            }
        }
    }

    public Set<Long> getFriends(Long user) {
        validateUsersExist(user);
        return friends.getOrDefault(user, Collections.emptySet());
    }

    public boolean removeFriends(Long userId, Long friendId) {
        if (friends.containsKey(userId) && friends.containsKey(friendId)) {
            getFriends(userId).remove(friendId);
            getFriends(friendId).remove(userId);
            return true;
        }
        return false;
    }

    public Set<Long> getCommonFriends(Long user1, Long user2) {
        validateUsersExist(user1, user2);
        Set<Long> user1friends = getFriends(user1);
        Set<Long> user2friends = getFriends(user2);
        Set<Long> commonFriends = new HashSet<>(user1friends);
        commonFriends.retainAll(user2friends);
        return commonFriends;
    }
}
