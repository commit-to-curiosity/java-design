package com.vidhyoday.authentication;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Optional;

public class AuthenticationService {

    private final static UserStore userStore = new UserStore();
    private final PasswordHasher passwordHasher = new PasswordHasher();

    public boolean register(String username, String password) {
        Optional<User> existingUser = userStore.getUser(username);
        if (existingUser.isPresent()) {
            System.out.println("User already exists: " + username);
            return false; // User already exists
        }

        System.out.println("Registering new user: " + username);
        byte[] salt = passwordHasher.generateSalt();
        byte[] passwordHash = null;
        try {
            passwordHash = passwordHasher.hashPassword(password, salt);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            System.out.println("Error hashing password: " + e.getMessage());
            return false; // Return false if hashing fails
        }
        assert passwordHash != null;
        User newUser = new User(username, passwordHash, salt);
        userStore.addUser(newUser);
        return true; // Return true if registration is successful
    }

    public boolean authenticate(String username, String password) {
        Optional<User> existingUser = userStore.getUser(username);
        if (existingUser.isEmpty()) {
            return false; // User does not exist
        }

        User user = existingUser.get();
        byte[] salt = user.getSalt();
        byte[] passwordHash = user.getPasswordHash();
        try {
            return passwordHasher.verifyPassword(password, salt, passwordHash);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            System.out.println("Error verifying password: " + e.getMessage());
            return false; // Return false if hashing fails
        }
    }
}
