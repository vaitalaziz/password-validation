import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {
    // minimum length test cases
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
    void hasMinLengthShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.hasMinLength(null, 8));
    }

    // contain digit test cases
    @Test
    void shouldReturnFalseWhenPasswordHasNoDigit() {
        assertFalse(PasswordValidator.containsDigit("Password"));
    }

    @Test
    void shouldReturnTrueWhenPasswordHasOneDigit() {
        assertTrue(PasswordValidator.containsDigit("Password1"));
    }

    @Test
    void shouldReturnTrueWhenPasswordHasMultipleDigits() {
        assertTrue(PasswordValidator.containsDigit("Pass123"));
    }

    @Test
    void shouldReturnTrueWhenPasswordContainsOnlyDigits() {
        assertTrue(PasswordValidator.containsDigit("123456"));
    }

    @Test
    void containsDigitShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.containsDigit(null));
    }

    // contain upper or lower cases
    @Test
    void containsUpperAndLowerShouldReturnFalseWhenOnlyUppercase() {
        assertFalse(PasswordValidator.containsUpperAndLower("PASSWORD"));
    }

    @Test
    void containsUpperAndLowerShouldReturnFalseWhenOnlyLowercase() {
        assertFalse(PasswordValidator.containsUpperAndLower("password"));
    }

    @Test
    void containsUpperAndLowerShouldReturnTrueWhenMixedCase() {
        assertTrue(PasswordValidator.containsUpperAndLower("Password"));
    }

    @Test
    void containsUpperAndLowerShouldReturnFalseWhenSingleLetter() {
        assertFalse(PasswordValidator.containsUpperAndLower("A"));
    }

    @Test
    void containsUpperAndLowerShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.containsUpperAndLower(null));
    }

    // is common password cases
    @Test
    void isCommonPasswordShouldReturnTrueForPassword() {
        assertTrue(PasswordValidator.isCommonPassword("password"));
    }

    @Test
    void isCommonPasswordShouldReturnTrueForPasswort1() {
        assertTrue(PasswordValidator.isCommonPassword("Passwort1"));
    }

    @Test
    void isCommonPasswordShouldReturnFalseForStrongPassword() {
        assertFalse(PasswordValidator.isCommonPassword("MyStrong123"));
    }

    @Test
    void isCommonPasswordShouldIgnoreUpperAndLowerCase() {
        assertTrue(PasswordValidator.isCommonPassword("PASSWORD"));
    }

    @Test
    void isCommonPasswordShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.isCommonPassword(null));
    }

    // isValid test cases
    @Test
    void isValidShouldReturnTrueForValidPassword() {
        assertFalse(PasswordValidator.isValid("Abcdef1g"));
        assertTrue(PasswordValidator.isValid("Abcdef1g!"));
    }

    @Test
    void isValidShouldReturnFalseWhenTooShort() {
        assertFalse(PasswordValidator.isValid("Abc1def"));
    }

    @Test
    void isValidShouldReturnFalseWhenNoDigit() {
        assertFalse(PasswordValidator.isValid("Abcdefgh"));
    }

    @Test
    void isValidShouldReturnFalseWhenNoUppercase() {
        assertFalse(PasswordValidator.isValid("abcdefg1"));
    }

    @Test
    void isValidShouldReturnFalseWhenNoLowercase() {
        assertFalse(PasswordValidator.isValid("ABCDEFG1"));
    }

    @Test
    void isValidShouldReturnFalseWhenCommonPassword() {
        assertFalse(PasswordValidator.isValid("Passwort1"));
    }

    @Test
    void isValidShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.isValid(null));
    }

    // special char test cases
    @Test
    void containsSpecialCharShouldReturnTrueWhenPasswordContainsExclamation() {
        assertTrue(PasswordValidator.containsSpecialChar("Password1!", "!@#$%^&*()-_+=?.,;:"));
    }

    @Test
    void containsSpecialCharShouldReturnTrueWhenPasswordContainsAtSign() {
        assertTrue(PasswordValidator.containsSpecialChar("Password1@", "!@#$%^&*()-_+=?.,;:"));
    }

    @Test
    void containsSpecialCharShouldReturnFalseWhenPasswordHasNoSpecialCharacter() {
        assertFalse(PasswordValidator.containsSpecialChar("Password1", "!@#$%^&*()-_+=?.,;:"));
    }

    @Test
    void containsSpecialCharShouldReturnFalseWhenPasswordIsNull() {
        assertFalse(PasswordValidator.containsSpecialChar(null, "!@#$%^&*()-_+=?.,;:"));
    }

}