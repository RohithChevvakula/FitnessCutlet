package com.fitnessCutlet.foodIntakes.calorieCalculator.model;

import com.fitnessCutlet.foodIntake.calorieCalculator.model.UserData;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserDataTest {

    @Test
    void returnsMultiplierForEverySupportedActivityLevel() {
        Map<String, Double> expectedMultipliers = Map.of(
                "sedentary", 1.2,
                "lightly-active", 1.375,
                "lightly-acitve", 1.375,
                "moderately-active", 1.55,
                "very-active", 1.725,
                "extremely-active", 1.9,
                "extremly-active", 1.9
        );

        expectedMultipliers.forEach((level, expected) -> {
            UserData data = validData();
            data.setFitnessLevel(level);

            assertThat(data.getActivityMultiplier()).as(level).isEqualTo(expected);
        });
    }

    @Test
    void trimsAndIgnoresCaseForActivityLevel() {
        UserData data = validData();
        data.setFitnessLevel("  VERY-ACTIVE  ");

        assertThat(data.getActivityMultiplier()).isEqualTo(1.725);
    }

    @Test
    void rejectsMissingActivityLevel() {
        UserData data = validData();
        data.setFitnessLevel(null);

        assertThatThrownBy(data::validate)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Fitness level is required.");
    }

    @Test
    void rejectsUnsupportedActivityLevel() {
        UserData data = validData();
        data.setFitnessLevel("occasionally-active");

        assertThatThrownBy(data::validate)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Unsupported fitness level: occasionally-active");
    }

    @Test
    void rejectsAgeOutsideAllowedRange() {
        assertInvalidField(data -> data.setAge(0));
        assertInvalidField(data -> data.setAge(121));
    }

    @Test
    void rejectsHeightOutsideAllowedRange() {
        assertInvalidField(data -> data.setHeight(0));
        assertInvalidField(data -> data.setHeight(120.01));
    }

    @Test
    void rejectsWeightOutsideAllowedRange() {
        assertInvalidField(data -> data.setWeight(0));
        assertInvalidField(data -> data.setWeight(1000.01));
    }

    @Test
    void rejectsMissingOrUnsupportedGender() {
        UserData missingGender = validData();
        missingGender.setGender(null);
        assertThatThrownBy(missingGender::validate)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Gender must be male or female for this BMR formula.");

        UserData unsupportedGender = validData();
        unsupportedGender.setGender("other");
        assertThatThrownBy(unsupportedGender::validate)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Gender must be male or female for this BMR formula.");
    }

    private void assertInvalidField(java.util.function.Consumer<UserData> invalidValue) {
        UserData data = validData();
        invalidValue.accept(data);

        assertThatThrownBy(data::validate)
                .isInstanceOf(IllegalArgumentException.class);
    }

    private UserData validData() {
        UserData data = new UserData();
        data.setAge(30);
        data.setHeight(70);
        data.setWeight(180);
        data.setGender("female");
        data.setFitnessLevel("moderately-active");
        return data;
    }
}
