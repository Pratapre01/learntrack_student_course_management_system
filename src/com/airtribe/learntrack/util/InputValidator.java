package com.airtribe.learntrack.util;

public final class InputValidator {
    private InputValidator() {
    }

    public static boolean isNotBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (!isNotBlank(email)) {
            return false;
        }

        return email.contains("@") && email.contains(".");
    }

    public static boolean isPositive(int number) {
        return number > 0;
    }
}
