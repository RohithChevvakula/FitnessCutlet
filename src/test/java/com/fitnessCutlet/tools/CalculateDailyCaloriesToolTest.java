
package com.fitnessCutlet.tools;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.CalorieCalculatorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentCaptor.forClass;
import static org.mockito.Mockito.*;

class CalculateDailyCaloriesToolTest {

    @Test
    void executePassesInputToCalculatorAndReturnsResult() {
        CalorieCalculatorService calculator =
                mock(CalorieCalculatorService.class);

        CalculateDailyCaloriesTool tool =
                new CalculateDailyCaloriesTool(calculator);

        CalculateDailyCaloriesTool.Input input =
                new CalculateDailyCaloriesTool.Input(
                        "male", 32, 70, 171, "moderately-active"
                );

        when(calculator.calculateDailyCalories(any(UserData.class)))
                .thenReturn(2684.0);

        CalculateDailyCaloriesTool.Result result = tool.execute(input);

        assertEquals(2684.0, result.estimatedDailyCalories());

        var captor = forClass(UserData.class);
        verify(calculator).calculateDailyCalories(captor.capture());

        UserData passedData = captor.getValue();
        assertEquals("male", passedData.getGender());
        assertEquals(32.0, passedData.getAge());
        assertEquals(70.0, passedData.getHeight());
        assertEquals(171.0, passedData.getWeight());
        assertEquals("moderately-active", passedData.getFitnessLevel());
    }
}
