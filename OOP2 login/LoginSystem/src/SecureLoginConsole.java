/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ACER
 */

import java.io.Console;
import java.util.Arrays;

/**
 * Simple console login program with 3 attempts.
 * Uses java.io.Console for secure password input (no characters shown while typing).
 * This is the recommended way in Java for console password entry.
 * 
 * Note: Showing * for each character while typing (with backspace support) 
 * requires advanced terminal handling and is not possible with pure standard Java.
 * 
 * Correct credentials for demo: 
 * username: admin
 * password: secret123
 */
public class SecureLoginConsole {

    private static final String CORRECT_USERNAME = "admin";
    private static final String CORRECT_PASSWORD = "secret123";
    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) {
        Console console = System.console();
        
        // Check if console is available (won't work in some IDEs or redirected input)
        if (console == null) {
            System.out.println("Error: No console available. Run this program from a real terminal/command prompt.");
            System.out.println("(Many IDEs like Eclipse/IntelliJ do not provide a full Console object)");
            System.exit(1);
        }

        System.out.println("=== Simple Login System ===");
        System.out.println("You have " + MAX_ATTEMPTS + " attempts.\n");

        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < MAX_ATTEMPTS && !loggedIn) {
            attempts++;
            System.out.printf("Attempt %d of %d%n", attempts, MAX_ATTEMPTS);

            // Read username (normal input)
            String username = console.readLine("Username: ").trim();

            // Read password securely – nothing is displayed while typing
            char[] passwordChars = console.readPassword("Password: ");
            String password = new String(passwordChars);

            // Clear sensitive data from memory as good practice
            Arrays.fill(passwordChars, ' ');

            System.out.println(); // empty line for readability

            if (CORRECT_USERNAME.equals(username) && CORRECT_PASSWORD.equals(password)) {
                System.out.println("Login successful! Welcome, " + username + "!");
                loggedIn = true;
            } else {
                if (attempts < MAX_ATTEMPTS) {
                    System.out.println("Invalid username or password. Try again.\n");
                } else {
                    System.out.println("Invalid credentials. All attempts used.");
                    System.out.println("Account locked. Goodbye.");
                }
            }
        }

        // Final message
        if (!loggedIn) {
            System.out.println("\nToo many failed attempts. Program will now exit.");
        }
    }
}