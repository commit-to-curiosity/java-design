package com.vidhyoday.authentication;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserStore {
    private final Map<String, User> users = new HashMap<>();

    public void addUser(User user) {
        users.put(user.getUsername(), user);
    }

    public Optional<User> getUser(String username) {
        return Optional.ofNullable(users.get(username));
    }
}
