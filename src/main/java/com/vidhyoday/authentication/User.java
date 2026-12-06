package com.vidhyoday.authentication;

public class User {
    private final String username;
    private final byte[] passwordHash;
    private final byte[] salt;

    public User(String username, byte[] passwordHash, byte[] salt) {
        this.username = username;
        this.passwordHash = passwordHash.clone();
        this.salt = salt.clone();
    }

    public String getUsername() {
        return username;
    }

    public byte[] getPasswordHash() {
        return passwordHash.clone();
    }

    public byte[] getSalt() {
        return salt.clone();
    }
}
