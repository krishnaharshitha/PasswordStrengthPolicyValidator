package com.klu;

import java.util.ArrayList;
import java.util.List;

public class ValidationResult {

    private boolean valid;
    private int score;
    private String strength;

    private List<String> errors;
    private List<String> suggestions;

    // Constructor
    public ValidationResult() {
        valid = true;
        score = 0;
        strength = "Weak";
        errors = new ArrayList<>();
        suggestions = new ArrayList<>();
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getStrength() {
        return strength;
    }

    public void setStrength(String strength) {
        this.strength = strength;
    }

    public List<String> getErrors() {
        return errors;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void addError(String error) {
        errors.add(error);
        valid = false;
    }

    public void addSuggestion(String suggestion) {
        suggestions.add(suggestion);
    }
}