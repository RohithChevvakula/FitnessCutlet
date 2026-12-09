
package com.fitnessCutlet.tools;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.CalorieCalculatorService;
import org.springframework.stereotype.Component;

// Estimates daily calorie needs
@Component
public class CalculateDailyCaloriesTool {

    private final CalorieCalculatorService calorieCalculatorService;

    public CalculateDailyCaloriesTool(
            CalorieCalculatorService calorieCalculatorService) {
        this.calorieCalculatorService = calorieCalculatorService;
    }

    public Result execute(Input input) {
        UserData userData = new UserData();

        userData.setGender(input.gender());
        userData.setAge(input.age());
        userData.setHeight(input.heightInches());
        userData.setWeight(input.weightPounds());
        userData.setFitnessLevel(input.fitnessLevel());

        double calories =
                calorieCalculatorService.calculateDailyCalories(userData);

        return new Result(calories);
    }

    public record Input(
            String gender,
            double age,
            double heightInches,
            double weightPounds,
            String fitnessLevel
    ) {}

    public record Result(double estimatedDailyCalories) {}
}
