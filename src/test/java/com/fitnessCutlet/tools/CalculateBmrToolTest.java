package com.fitnessCutlet.tools;


import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.Bmr;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentCaptor.forClass;
import static org.mockito.Mockito.*;

class CalculateBmrToolTest {

    @Test
    void executeReturnsBmrCalculatedByService() {
        Bmr bmr = mock(Bmr.class);
        CalculateBmrTool tool = new CalculateBmrTool(bmr);

        var input = new CalculateBmrTool.Input(
                "male", 32, 70, 171
        );

        when(bmr.calculate(any(UserData.class))).thenReturn(1740.0);

        var result = tool.execute(input);

        assertEquals(1740.0, result.estimatedBmrCalories());

        var captor = forClass(UserData.class);
        verify(bmr).calculate(captor.capture());

        UserData passedData = captor.getValue();
        assertEquals("male", passedData.getGender());
        assertEquals(32.0, passedData.getAge());
        assertEquals(70.0, passedData.getHeight());
        assertEquals(171.0, passedData.getWeight());
    }

    @Test
    void executeRejectsInvalidGender() {
        Bmr bmr = mock(Bmr.class);
        CalculateBmrTool tool = new CalculateBmrTool(bmr);

        var input = new CalculateBmrTool.Input(
                "unknown", 32, 70, 171
        );

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> tool.execute(input)
        );

        verifyNoInteractions(bmr);
    }
}
