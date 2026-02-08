package org.alexander.task;

public class TypeFilter {
    public static Object type(String input) {
        if (input == null || input.trim().isEmpty()) {
            return "";
        }

        String trimmed = input.trim();

        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {

        }

        try {
            return Long.parseLong(trimmed);
        } catch (NumberFormatException e) {

        }

        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {

        }

        return trimmed;
    }
}
