package org.example.validation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ValidEmailValidatorTest {

    private ValidEmailValidator validator;

    @BeforeEach
    void setUp() {
        validator = new ValidEmailValidator();
        validator.initialize(null);
    }

    @Test
    void isValid_ValidEmail_ReturnsTrue() {
        // Given
        String validEmail = "test@example.com";

        // When
        boolean result = validator.isValid(validEmail, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_NullEmail_ReturnsFalse() {
        // When
        boolean result = validator.isValid(null, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void isValid_EmptyEmail_ReturnsFalse() {
        // Given
        String emptyEmail = "";

        // When
        boolean result = validator.isValid(emptyEmail, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void isValid_WhitespaceEmail_ReturnsFalse() {
        // Given
        String whitespaceEmail = "   ";

        // When
        boolean result = validator.isValid(whitespaceEmail, null);

        // Then
        assertThat(result).isFalse();
    }

    @Test
    void isValid_ValidEmails_ReturnsTrue() {
        // Test various valid email formats
        assertThat(validator.isValid("test@example.com", null)).isTrue();
        assertThat(validator.isValid("user.name@domain.co.uk", null)).isTrue();
        assertThat(validator.isValid("user+tag@example.org", null)).isTrue();
        assertThat(validator.isValid("user123@test-domain.com", null)).isTrue();
        assertThat(validator.isValid("user@subdomain.example.com", null)).isTrue();
    }

    @Test
    void isValid_InvalidEmails_ReturnsFalse() {
        // Test various invalid email formats
        assertThat(validator.isValid("invalid-email", null)).isFalse();
        assertThat(validator.isValid("@example.com", null)).isFalse();
        assertThat(validator.isValid("user@", null)).isFalse();
        assertThat(validator.isValid("user@.com", null)).isFalse();
        assertThat(validator.isValid("user name@example.com", null)).isFalse();
        assertThat(validator.isValid("user@example com", null)).isFalse();
        assertThat(validator.isValid("user@@example.com", null)).isFalse();
    }

    @Test
    void isValid_EmailWithSpecialCharacters_ReturnsTrue() {
        // Given
        String emailWithSpecialChars = "user.name+tag@example-domain.com";

        // When
        boolean result = validator.isValid(emailWithSpecialChars, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_EmailWithNumbers_ReturnsTrue() {
        // Given
        String emailWithNumbers = "user123@example123.com";

        // When
        boolean result = validator.isValid(emailWithNumbers, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_EmailWithHyphens_ReturnsTrue() {
        // Given
        String emailWithHyphens = "user-name@example-domain.com";

        // When
        boolean result = validator.isValid(emailWithHyphens, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_EmailWithUnderscores_ReturnsTrue() {
        // Given
        String emailWithUnderscores = "user_name@example.com";

        // When
        boolean result = validator.isValid(emailWithUnderscores, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_EmailWithDots_ReturnsTrue() {
        // Given
        String emailWithDots = "user.name@example.com";

        // When
        boolean result = validator.isValid(emailWithDots, null);

        // Then
        assertThat(result).isTrue();
    }

    @Test
    void isValid_EmailWithMultipleDots_ReturnsTrue() {
        // Given
        String emailWithMultipleDots = "user.name@example.co.uk";

        // When
        boolean result = validator.isValid(emailWithMultipleDots, null);

        // Then
        assertThat(result).isTrue();
    }
}
