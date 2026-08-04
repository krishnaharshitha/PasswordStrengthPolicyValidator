package com.klu;

public class PasswordValidator {

    // Small banned password list
    private static final String[] COMMON_PASSWORDS = {
            "password",
            "password123",
            "admin",
            "admin123",
            "welcome",
            "welcome123",
            "qwerty",
            "abc123",
            "123456",
            "12345678",
            "letmein"
    };

    public ValidationResult validate(String username, String password) {

        ValidationResult result = new ValidationResult();

        int score = 0;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        // Check empty password
        if (password == null || password.trim().isEmpty()) {
            result.addError("Password cannot be empty.");
            result.addSuggestion("Enter a valid password.");
            return result;
        }

        // Minimum length
        if (password.length() >= PasswordPolicy.MIN_LENGTH) {
            score += 2;
        } else {
            result.addError("Password must contain at least "
                    + PasswordPolicy.MIN_LENGTH + " characters.");
            result.addSuggestion("Increase the password length.");
        }

        // Scan password only once
        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            }
            else if (Character.isLowerCase(ch)) {
                hasLower = true;
            }
            else if (Character.isDigit(ch)) {
                hasDigit = true;
            }
            else {
                hasSymbol = true;
            }

            // Whitespace check
            if (Character.isWhitespace(ch)
                    && !PasswordPolicy.ALLOW_WHITESPACE) {

                result.addError("Whitespace is not allowed.");
                result.addSuggestion("Remove spaces from the password.");
            }

            // Unicode check
            if (ch > 127 && !PasswordPolicy.ALLOW_UNICODE) {

                result.addError("Unicode characters are not allowed.");
                result.addSuggestion("Use standard English characters.");
            }
        }

        // Uppercase
        if (hasUpper) {
            score++;
        } else {
            result.addError("Uppercase letter missing.");
            result.addSuggestion("Add at least one uppercase letter.");
        }

        // Lowercase
        if (hasLower) {
            score++;
        } else {
            result.addError("Lowercase letter missing.");
            result.addSuggestion("Add at least one lowercase letter.");
        }

        // Digit
        if (hasDigit) {
            score++;
        } else {
            result.addError("Digit missing.");
            result.addSuggestion("Add at least one digit.");
        }

        // Symbol
        if (hasSymbol) {
            score++;
        } else {
            result.addError("Special character missing.");
            result.addSuggestion("Add at least one special character.");
        }

        // Username check (case-insensitive)
        if (username != null &&
                password.toLowerCase().contains(username.toLowerCase())) {

            result.addError("Password should not contain the username.");
            result.addSuggestion("Remove your username from the password.");
        }
        else {
            score++;
        }

        // Common password check
        for (String common : COMMON_PASSWORDS) {

            if (password.equalsIgnoreCase(common)) {

                result.addError("This is a common password.");
                result.addSuggestion("Choose a more unique password.");
                break;
            }
        }

        // ===== Part 2 starts from here =====
        // -----------------------------------------------------
        // Repeated consecutive characters
        // -----------------------------------------------------

        int repeatCount = 1;

        for (int i = 1; i < password.length(); i++) {

            if (password.charAt(i) == password.charAt(i - 1)) {

                repeatCount++;

                if (repeatCount > PasswordPolicy.MAX_REPEATED_CHARACTERS) {

                    result.addError("Too many repeated consecutive characters.");
                    result.addSuggestion("Avoid repeating the same character multiple times.");
                    break;
                }

            } else {

                repeatCount = 1;
            }
        }

        if (repeatCount <= PasswordPolicy.MAX_REPEATED_CHARACTERS) {
            score++;
        }

        // -----------------------------------------------------
        // Sequential characters
        // Examples:
        // abcd
        // 1234
        // xyz
        // -----------------------------------------------------

        boolean sequential = false;

        for (int i = 0; i < password.length() - 2; i++) {

            char first = password.charAt(i);
            char second = password.charAt(i + 1);
            char third = password.charAt(i + 2);

            if ((second == first + 1) &&
                (third == second + 1)) {

                sequential = true;
                break;
            }
        }

        if (sequential) {

            result.addError("Sequential characters detected.");
            result.addSuggestion("Avoid sequences like abc or 123.");

        } else {

            score++;
        }

        // -----------------------------------------------------
        // Save Score
        // -----------------------------------------------------

        result.setScore(score);

        // Calculate Strength
        StrengthCalculator.calculateStrength(result);

        return result;
    }

}