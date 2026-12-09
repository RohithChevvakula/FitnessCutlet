
package com.fitnessCutlet.foodIntake.calorieCalculator.controller;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.CalcResponse;
import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.CalorieCalculatorService;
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
