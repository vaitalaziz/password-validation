import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @Test
    void shouldReturnFalseWhenPasswordHasSevenCharacters() {
        assertFalse(PasswordValidator.hasMinLength("Abc1234", 8));
    }

    @Test
    void shouldReturnTrueWhenPasswordHasEightCharacters() {
        assertTrue(PasswordValidator.hasMinLength("Abc12345", 8));
    }

    @Test
    void shouldReturnTrueWhenPasswordHasNineCharacters() {
        assertTrue(PasswordValidator.hasMinLength("Abc123456", 8));
    }

    @Test
    void shouldReturnFalseWhenPasswordIsEmpty() {
        assertFalse(PasswordValidator.hasMinLength("", 8));
    }

    @Test
    void shouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.hasMinLength(null, 8));
    }

}