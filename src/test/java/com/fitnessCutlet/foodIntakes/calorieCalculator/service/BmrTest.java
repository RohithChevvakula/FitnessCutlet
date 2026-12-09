package com.fitnessCutlet.foodIntakes.calorieCalculator.service;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import com.fitnessCutlet.foodIntake.calorieCalculator.service.Bmr;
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

        assertThat(result).isCloseTo(1782.716266, org.assertj.core.data.Offset.offset(0.000001));
    }

    @Test
    void calculateReturnsFemaleBmr() {
        UserData data = validData();
        data.setGender("Female");

        double result = bmr.calculate(data);

        assertThat(result).isCloseTo(1616.716266, org.assertj.core.data.Offset.offset(0.000001));
    }

    @Test
    void calculateTrimsGenderWhitespace() {
        UserData data = validData();
        data.setGender("  MALE  ");

        assertThat(bmr.calculate(data)).isCloseTo(1782.716266,
                org.assertj.core.data.Offset.offset(0.000001));
    }

    @Test
    void maleBmrIs166CaloriesHigherThanFemaleBmr() {
        UserData maleData = validData();
        maleData.setGender("male");
        UserData femaleData = validData();
        femaleData.setGender("female");

        assertThat(bmr.calculate(maleData) - bmr.calculate(femaleData)).isEqualTo(166.0);
    }

    @Test
    void eachAdditionalYearReducesBmrByFiveCalories() {
        UserData youngerData = validData();
        youngerData.setGender("female");
        UserData olderData = validData();
        olderData.setGender("female");
        olderData.setAge(youngerData.getAge() + 1);

        assertThat(bmr.calculate(olderData)).isEqualTo(bmr.calculate(youngerData) - 5.0);
    }

    @Test
    void calculateConvertsPoundsAndInchesBeforeApplyingFormula() {
        UserData data = new UserData();
        data.setAge(25);
        data.setHeight(72);
        data.setWeight(200);
        data.setGender("male");

        // Mifflin-St Jeor: 10*(200 lb in kg) + 6.25*(72 in in cm) - 5*25 + 5.
        assertThat(bmr.calculate(data)).isCloseTo(1930.18474,
                org.assertj.core.data.Offset.offset(0.0001));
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
