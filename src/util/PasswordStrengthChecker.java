package util;

import exception.WeakPasswordException;

public class PasswordStrengthChecker {

    public static void validate(String password) throws WeakPasswordException {

        if (password.length() < ConfigReader.getMinLength()) {
            throw new WeakPasswordException("Password too short.");
        }

        if (ConfigReader.requireUppercase() && !password.matches(".*[A-Z].*")) {
            throw new WeakPasswordException("Password must contain uppercase letter.");
        }

        if (ConfigReader.requireDigit() && !password.matches(".*\\d.*")) {
            throw new WeakPasswordException("Password must contain a digit.");
        }

        if (ConfigReader.requireSymbol()
                && !password.matches(".*[@#$%^&+=!].*")) {
            throw new WeakPasswordException("Password must contain a symbol.");
        }
    }
}
