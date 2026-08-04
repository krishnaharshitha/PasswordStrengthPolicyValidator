package com.klu;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println(" Password Strength & Policy Validator");
        System.out.println("========================================");

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        PasswordValidator validator = new PasswordValidator();

        ValidationResult result = validator.validate(username, password);

        System.out.println("\n========================================");
        System.out.println("VALIDATION REPORT");
        System.out.println("========================================");

        if (result.isValid()) {
            System.out.println("Password Status : VALID");
        } else {
            System.out.println("Password Status : INVALID");
        }

        System.out.println("Strength : " + result.getStrength());
        System.out.println("Score : " + result.getScore());

        System.out.println("\nErrors:");

        if (result.getErrors().isEmpty()) {
            System.out.println("None");
        } else {
            for (String error : result.getErrors()) {
                System.out.println("- " + error);
            }
        }

        System.out.println("\nSuggestions:");

        if (result.getSuggestions().isEmpty()) {
            System.out.println("No suggestions. Strong password!");
        } else {
            for (String suggestion : result.getSuggestions()) {
                System.out.println("- " + suggestion);
            }
        }

        sc.close();
    }
}