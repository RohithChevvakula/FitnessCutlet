
package com.fitnessCutlet.foodIntake.calorieCalculator.model;

import lombok.Data;

@Data
public class UserData {
    private String fitnessLevel;
    private String gender;
    private double age;
    private double height; // inches
    private double weight; // pounds

    public double getActivityMultiplier() {
        if (fitnessLevel == null) {
            throw new IllegalArgumentException(
                    "Fitness level is required."
            );
        }

        return switch (fitnessLevel.trim().toLowerCase()) {
            case "sedentary" -> 1.2;
            case "lightly-active", "lightly-acitve" -> 1.375;
            case "moderately-active" -> 1.55;
            case "very-active" -> 1.725;
            case "extremely-active", "extremly-active" -> 1.9;
            default -> throw new IllegalArgumentException(
                    "Unsupported fitness level: " + fitnessLevel
            );
        };
    }

    public void validate() {
        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException(
                    "Age must be greater than 0 and at most 120."
            );
        }

        if (height <= 0 || height > 120) {
            throw new IllegalArgumentException(
                    "Height must be greater than 0 and at most 120 inches."
            );
        }

        if (weight <= 0 || weight > 1000) {
            throw new IllegalArgumentException(
                    "Weight must be greater than 0 and at most 1000 pounds."
            );
        }

        if (gender == null ||
                !(gender.trim().equalsIgnoreCase("male") ||
                        gender.trim().equalsIgnoreCase("female"))) {
            throw new IllegalArgumentException(
                    "Gender must be male or female for this BMR formula."
            );
        }

        getActivityMultiplier();
    }
}
