
package com.fitnessCutlet.FoodIntake.CalorieCalculator.service;

import com.fitnessCutlet.FoodIntake.CalorieCalculator.model.UserData;
import org.springframework.stereotype.Component;

@Component
public class Bmr {

    public double calculate(UserData data) {
        double weightKg = data.getWeight() * 0.45359237;
        double heightCm = data.getHeight() * 2.54;

        double base =
                (10 * weightKg)
                        + (6.25 * heightCm)
                        - (5 * data.getAge());

        if (data.getGender().trim().equalsIgnoreCase("male")) {
            return base + 5;
        }

        return base - 161;
    }
}
