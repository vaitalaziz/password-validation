public final class PasswordValidator {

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
        return false;
    }

    public static boolean isValid(String password) {
        return false;
    }
}