package com.fitnessCutlet.agent.nutrition;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.CalorieCalculatorService;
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
