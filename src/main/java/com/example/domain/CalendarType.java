package com.example.domain;

import com.example.domain.valueobjects.Year;

public enum CalendarType {
    COMMON_YEAR("Обычный год"),
    LEAP_YEAR("Високосный год");

    private final String description;

    CalendarType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public static CalendarType fromYear(Year year) {
        return year.isLeap() ? LEAP_YEAR : COMMON_YEAR;
    }
}
