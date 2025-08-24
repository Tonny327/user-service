package org.example.validation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ValidAgeValidatorTest {

    private ValidAgeValidator validator;

    @BeforeEach
    void setUp() {
        validator = new ValidAgeValidator();
        validator.initialize(null);
    }

    @Test
    void isValid_ValidAge_ReturnsTrue() {
        // Given
        Integer validAge = 25;

        // When
        boolean result = validator.isValid(validAge, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_NullAge_ReturnsFalse() {
        // When
        boolean result = validator.isValid(null, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void isValid_ZeroAge_ReturnsTrue() {
        // Given
        Integer zeroAge = 0;

        // When
        boolean result = validator.isValid(zeroAge, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_MaximumAge_ReturnsTrue() {
        // Given
        Integer maxAge = 150;

        // When
        boolean result = validator.isValid(maxAge, null);

        // Then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 18, 25, 50, 100, 150})
    void isValid_VariousValidAges_ReturnsTrue(int age) {
        // When
        boolean result = validator.isValid(age, null);

        // Then
        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -10, -100})
    void isValid_NegativeAges_ReturnsFalse(int age) {
        // When
        boolean result = validator.isValid(age, null);

        // Then
        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @ValueSource(ints = {151, 200, 1000})
    void isValid_AgesAboveMaximum_ReturnsFalse(int age) {
        // When
        boolean result = validator.isValid(age, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void isValid_BoundaryValues_ReturnsExpectedResults() {
        // Test boundary values
        assertThat(validator.isValid(-1, null)).isFalse();  // Just below minimum
        assertThat(validator.isValid(0, null)).isTrue();    // Minimum valid
        assertThat(validator.isValid(150, null)).isTrue();  // Maximum valid
        assertThat(validator.isValid(151, null)).isFalse(); // Just above maximum
    }

    @Test
    void isValid_CommonAgeValues_ReturnsTrue() {
        // Test common age values
        assertThat(validator.isValid(18, null)).isTrue();   // Legal adult age
        assertThat(validator.isValid(21, null)).isTrue();   // Legal drinking age in some countries
        assertThat(validator.isValid(65, null)).isTrue();   // Retirement age
        assertThat(validator.isValid(100, null)).isTrue();  // Centenarian
    }

    @Test
    void isValid_EdgeCases_ReturnsExpectedResults() {
        // Test edge cases
        assertThat(validator.isValid(Integer.MIN_VALUE, null)).isFalse(); // Very negative
        assertThat(validator.isValid(Integer.MAX_VALUE, null)).isFalse(); // Very large
    }
}
