package com.fitnessCutlet.agent.nutrition;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.CalorieCalculatorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class NutritionAgentTest {

    @Test
    void assessReturnsEstimatedDailyCalories() {
        CalorieCalculatorService calculator =
                mock(CalorieCalculatorService.class);

        NutritionAgent agent = new NutritionAgent(calculator);
        UserData userData = new UserData();

        when(calculator.calculateDailyCalories(userData))
                .thenReturn(2684.0);

        NutritionAgent.NutritionAssessment result =
                agent.assess(userData);

        assertEquals(2684.0, result.estimatedDailyCalories());
        verify(calculator).calculateDailyCalories(userData);
    }
}
