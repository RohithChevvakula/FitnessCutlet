package com.fitnessCutlet.foodIntake.calorieCalculator.service;



import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import org.springframework.stereotype.Service;

@Service
public class CalorieCalculatorService {

    private final Bmr bmr;

    public CalorieCalculatorService(Bmr bmr) {
        this.bmr = bmr;
    }

    public double calculateDailyCalories(UserData input) {
        input.validate();

        double restingCalories = bmr.calculate(input);
        double activityMultiplier = input.getActivityMultiplier();

        return restingCalories * activityMultiplier;
    }
}

