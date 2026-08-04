package com.klu;

public class PasswordPolicy {

    // Minimum password length
    public static final int MIN_LENGTH = 8;

    // Maximum allowed consecutive repeated characters
    public static final int MAX_REPEATED_CHARACTERS = 2;

    // Password requirements
    public static final boolean REQUIRE_UPPERCASE = true;
    public static final boolean REQUIRE_LOWERCASE = true;
    public static final boolean REQUIRE_DIGIT = true;
    public static final boolean REQUIRE_SYMBOL = true;

    // Unicode policy
    // true = allow Unicode
    // false = reject Unicode characters
    public static final boolean ALLOW_UNICODE = false;

    // Allow spaces?
    public static final boolean ALLOW_WHITESPACE = false;

    // Strength score levels
    public static final int WEAK_SCORE = 4;
    public static final int MEDIUM_SCORE = 7;

    private PasswordPolicy() {
        // Prevent object creation
    }
}