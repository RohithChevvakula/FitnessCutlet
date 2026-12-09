package com.fitnessCutlet.agent.nutrition;

import com.fitnessCutlet.FoodIntake.CalorieCalculator.model.UserData;
import com.fitnessCutlet.FoodIntake.CalorieCalculator.service.CalorieCalculatorService;
import org.springframework.stereotype.Component;

@Component
public class NutritionAgent {

    private final CalorieCalculatorService calorieCalculatorService;

    public NutritionAgent(
            CalorieCalculatorService calorieCalculatorService) {
        this.calorieCalculatorService = calorieCalculatorService;
    }

    public NutritionAssessment assess(UserData userData) {
        double dailyCalories =
                calorieCalculatorService.calculateDailyCalories(userData);

        return new NutritionAssessment(dailyCalories);
    }

    public record NutritionAssessment(double estimatedDailyCalories) {
    }
}
