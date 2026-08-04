package com.klu;

public class StrengthCalculator {

    public static void calculateStrength(ValidationResult result) {

        int score = result.getScore();

        if (score <= PasswordPolicy.WEAK_SCORE) {
            result.setStrength("WEAK");
        }
        else if (score <= PasswordPolicy.MEDIUM_SCORE) {
            result.setStrength("MEDIUM");
        }
        else {
            result.setStrength("STRONG");
        }
    }
}