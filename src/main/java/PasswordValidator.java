import java.util.Locale;
import java.util.Set;

public final class PasswordValidator {
    private static final Set<String> COMMON_PASSWORDS = Set.of(
            "password",
            "passwort1",
            "12345678",
            "aa345678"
    );

    public static boolean hasMinLength(String password, int min) {
        if (password == null) {
            return false;
        }

        return password.length() >= min;
    }

    public static boolean containsDigit(String password) {
        if (password == null) {
            return false;
        }

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }

        return false;
    }

    public static boolean containsUpperAndLower(String password) {
        if (password == null) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }

            if (Character.isLowerCase(c)) {
                hasLower = true;
            }
        }

        return hasUpper && hasLower;
    }

    public static boolean isCommonPassword(String password) {

        if (password == null) {
            return false;
        }

        return COMMON_PASSWORDS.contains(password.trim().toLowerCase(Locale.ROOT));
    }

    public static boolean isValid(String password) {

        if (!hasMinLength(password, 8)) {
            return false;
        }

        if (!containsDigit(password)) {
            return false;
        }

        if (!containsUpperAndLower(password)) {
            return false;
        }

        if (isCommonPassword(password)) {
            return false;
        }

        if (!containsSpecialChar(password, "!@#$%^&*()-_+=?.,;:")) {
            return false;
        }

        return true;
    }

    public static boolean containsSpecialChar(String password, String allowed) {

        if (password == null) {
            return false;
        }

        for (char c : password.toCharArray()) {
            if (allowed.indexOf(c) != -1) {
                return true;
            }
        }

        return false;
    }
}