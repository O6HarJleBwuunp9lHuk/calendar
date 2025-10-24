package com.example.domain.valueobjects;

public record Month(int value) {
    private static final int MIN_MONTH = 1;
    private static final int MAX_MONTH = 12;

    public Month {
        if (value < MIN_MONTH || value > MAX_MONTH) {
            throw new IllegalArgumentException(
                "Month must be in range from " + MIN_MONTH + " to " + MAX_MONTH + ": " + value
            );
        }
    }

    public String getName() {
        return java.time.Month.of(value).getDisplayName(
            java.time.format.TextStyle.FULL,
            java.util.Locale.ENGLISH
        );
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
