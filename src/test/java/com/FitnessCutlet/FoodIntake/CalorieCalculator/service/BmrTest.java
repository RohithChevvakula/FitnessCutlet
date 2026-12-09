package com.FitnessCutlet.FoodIntake.CalorieCalculator.service;

import com.FitnessCutlet.FoodIntake.CalorieCalculator.model.UserData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BmrTest {

    private Bmr bmr;

    @BeforeEach
    void setUp() {
        bmr = new Bmr();
    }

    @Test
    void calculateReturnsMaleBmr() {
        UserData data = validData();
        data.setGender("male");

        double result = bmr.calculate(data);

        assertThat(result).isCloseTo(1754.642153, org.assertj.core.data.Offset.offset(0.000001));
    }

    @Test
    void calculateReturnsFemaleBmr() {
        UserData data = validData();
        data.setGender("Female");

        double result = bmr.calculate(data);

        assertThat(result).isCloseTo(1588.642153, org.assertj.core.data.Offset.offset(0.000001));
    }

    @Test
    void calculateTrimsGenderWhitespace() {
        UserData data = validData();
        data.setGender("  MALE  ");

        assertThat(bmr.calculate(data)).isCloseTo(1754.642153,
                org.assertj.core.data.Offset.offset(0.000001));
    }

    private UserData validData() {
        UserData data = new UserData();
        data.setAge(30);
        data.setHeight(70);
        data.setWeight(180);
        data.setFitnessLevel("moderately-active");
        return data;
    }
}
