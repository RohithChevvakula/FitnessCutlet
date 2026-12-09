
package com.FitnessCutlet.FoodIntake.CalorieCalculator.controller;

import com.FitnessCutlet.FoodIntake.CalorieCalculator.model.CalcResponse;
import com.FitnessCutlet.FoodIntake.CalorieCalculator.model.UserData;
import com.FitnessCutlet.FoodIntake.CalorieCalculator.service.CalorieCalculatorService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
public class CalcController {

    private final CalorieCalculatorService calorieCalculatorService;

    public CalcController(
            CalorieCalculatorService calorieCalculatorService) {
        this.calorieCalculatorService = calorieCalculatorService;
    }

    @PostMapping(
            value = "/cal",
            consumes = "application/json",
            produces = "application/json"
    )
    public CalcResponse calculate(@RequestBody UserData input) {
        double calories =
                calorieCalculatorService.calculateDailyCalories(input);

        CalcResponse response = new CalcResponse();
        response.setAmoutOfCalories(calories);

        return response;
    }
}
