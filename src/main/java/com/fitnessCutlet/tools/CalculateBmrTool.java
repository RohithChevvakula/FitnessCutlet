package com.fitnessCutlet.tools;


import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.Bmr;
import org.springframework.stereotype.Component;

// Estimates resting calorie expenditure
@Component
public class CalculateBmrTool {

    private final Bmr bmr;

    public CalculateBmrTool(Bmr bmr) {
        this.bmr = bmr;
    }

    public Result execute(Input input) {
        UserData userData = new UserData();
        userData.setGender(input.gender());
        userData.setAge(input.age());
        userData.setHeight(input.heightInches());
        userData.setWeight(input.weightPounds());

        validateInput(input);

        double value = bmr.calculate(userData);
        return new Result(value);
    }

    private void validateInput(Input input) {
        if (input.gender() == null ||
                !(input.gender().equalsIgnoreCase("male") ||
                        input.gender().equalsIgnoreCase("female"))) {
            throw new IllegalArgumentException(
                    "Gender must be male or female."
            );
        }

        if (input.age() <= 0 || input.age() > 120) {
            throw new IllegalArgumentException("Invalid age.");
        }

        if (input.heightInches() <= 0 || input.heightInches() > 120) {
            throw new IllegalArgumentException("Invalid height in inches.");
        }

        if (input.weightPounds() <= 0 || input.weightPounds() > 1000) {
            throw new IllegalArgumentException("Invalid weight in pounds.");
        }
    }

    public record Input(
            String gender,
            double age,
            double heightInches,
            double weightPounds
    ) {}

    public record Result(double estimatedBmrCalories) {}
}
