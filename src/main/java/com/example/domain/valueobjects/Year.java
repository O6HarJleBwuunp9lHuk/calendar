package com.example.domain.valueobjects;

public record Year(int value) {
    private static final int MIN_YEAR = 1600;

    public Year {
        if (value < MIN_YEAR) {
            throw new IllegalArgumentException(
                "Year must be at least " + MIN_YEAR + ": " + value
            );
        }
    }

    public boolean isLeap() {
        return (value % 4 == 0 && value % 100 != 0) || (value % 400 == 0);
    }
}
