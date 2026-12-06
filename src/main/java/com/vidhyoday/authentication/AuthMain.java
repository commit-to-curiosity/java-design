package com.vidhyoday.authentication;

public class AuthMain {
    public static void main(String[] args) {
        AuthenticationService authService = new AuthenticationService();

        // Register a new user
        String username = "testUser";
        String password = "securePassword123";

        boolean registrationSuccess = authService.register(username, password);
        System.out.println("Registration successful: " + registrationSuccess);

        // Attempt to authenticate the user
        boolean authenticationSuccess = authService.authenticate(username, password);
        System.out.println("Authentication successful: " + authenticationSuccess);

        // Attempt to authenticate with wrong password
        boolean authenticationFail = authService.authenticate(username, "wrongPassword");
        System.out.println("Authentication with wrong password: " + authenticationFail);
    }
}
