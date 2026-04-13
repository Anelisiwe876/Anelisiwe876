package com.mycompany.quickchatapp;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Login {

    // Declare all variables
    String firstName;
    String lastName;
    String username;
    String password;
    String cellPhoneNumber;

    // Initialize user details
    public Login(String firstName, String lastName, String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // Check if username contains an underscore and is no more than 5 characters long
    public boolean checkUserName() {
        boolean hasUnderscore;
        boolean correctLength;

        hasUnderscore = username.contains("_");
        correctLength = username.length() <= 5;

        return hasUnderscore && correctLength;
    }
    // Check if password meets complexity requirements
    public boolean checkPasswordComplexity() {
        boolean hasUpper;
        boolean hasDigit;
        boolean hasSpecial;
        boolean correctLength;

        hasUpper = false;
        hasDigit = false;
        hasSpecial = false;
        correctLength = password.length() >= 8;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }

        return correctLength && hasUpper && hasDigit && hasSpecial;
    }
    // Check if cellphone number contains international code and is a correct length
    public boolean checkCellPhoneNumber() {
        boolean isValid;

        isValid = cellPhoneNumber.matches("^\\+\\d{1,10}$");

        return isValid;
    }
    // Register user and return appropriate message
    public String registerUser() {
        String message;

        if (!checkUserName()) {
            message = "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
        } else if (!checkPasswordComplexity()) {
            message = "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        } else if (!checkCellPhoneNumber()) {
            message = "Cell phone number incorrectly formatted or does not contain international code.";
        } else {
            message = "Registration successful.";
        }

        return message;
    }
    // Verify login details match stored registration details
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        boolean usernameMatch;
        boolean passwordMatch;

        usernameMatch = username.equals(enteredUsername);
        passwordMatch = password.equals(enteredPassword);

        return usernameMatch && passwordMatch;
    }
    // Return appropriate login status message
    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        String message;

        if (loginUser(enteredUsername, enteredPassword)) {
            message = "Welcome " + firstName + " " + lastName + " it is great to see you again.";
        } else {
            message = "Username or password incorrect, please try again.";
        }

        return message;
    }
}