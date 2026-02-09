package org.alexander.task;

public class TypeFilter {
    public static Object type(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String trimmed = input.trim();

        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException ignored) {

        }

        try {
            return Long.parseLong(trimmed);
        } catch (NumberFormatException ignored) {

        }

        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException ignored) {

        }

        return trimmed;
    }
}
