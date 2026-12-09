package com.FitnessCutlet.FoodIntake.CalorieCalculator.service;



import com.FitnessCutlet.FoodIntake.CalorieCalculator.model.UserData;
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

