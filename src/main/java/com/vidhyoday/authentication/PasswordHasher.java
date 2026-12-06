package com.vidhyoday.authentication;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

public class PasswordHasher {

    private static final int SALT_LENGTH = 16; // Length of the salt in bytes
    private static final int ITERATIONS = 1000;
    private static final int KEY_LENGTH = 256; // Length of the derived key in bits

    private final SecureRandom random = new SecureRandom();

    public byte[] generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        return salt;
    }

    public byte[] hashPassword(String password, byte[] salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException {

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS, KEY_LENGTH
        );
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        return factory.generateSecret(spec).getEncoded();
    }

    public boolean verifyPassword(String password, byte[] salt, byte[] storedHash)
            throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] hash = hashPassword(password, salt);
        return java.util.Arrays.equals(hash, storedHash);
    }

}
