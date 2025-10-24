package com.example.domain.valueobjects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для Value Object Year")
class YearTest {

    @Test
    @DisplayName("Создание года с корректным значением")
    void shouldCreateYearWithValidValue() {
        // Given & When
        Year year = new Year(2024);

        // Then
        assertEquals(2024, year.value());
    }

    @ParameterizedTest
    @ValueSource(ints = {1599, 0, -100})
    @DisplayName("Должен бросать исключение для невалидных годов")
    void shouldThrowExceptionForInvalidYears(int invalidYear) {
        // When & Then
        Exception exception = assertThrows(IllegalArgumentException.class, () -> new Year(invalidYear));
        assertTrue(exception.getMessage().contains("Год должен быть не менее 1600"));
    }

    @ParameterizedTest
    @ValueSource(ints = {2024, 2000, 2016, 1600})
    @DisplayName("Должен корректно определять високосные годы")
    void shouldCorrectlyIdentifyLeapYears(int leapYear) {
        // Given
        Year year = new Year(leapYear);

        // When & Then
        assertTrue(year.isLeap());
    }

    @ParameterizedTest
    @ValueSource(ints = {2023, 1900, 1800, 1700})
    @DisplayName("Должен корректно определять обычные годы")
    void shouldCorrectlyIdentifyCommonYears(int commonYear) {
        // Given
        Year year = new Year(commonYear);

        // When & Then
        assertFalse(year.isLeap());
    }

    @Test
    @DisplayName("Годы должны быть равны по значению")
    void shouldBeEqualByValue() {
        // Given
        Year year1 = new Year(2024);
        Year year2 = new Year(2024);

        // When & Then
        assertEquals(year1, year2);
        assertEquals(year1.hashCode(), year2.hashCode());
    }

    @Test
    @DisplayName("Годы должны быть разными при разных значениях")
    void shouldNotBeEqualForDifferentValues() {
        // Given
        Year year1 = new Year(2024);
        Year year2 = new Year(2023);

        // When & Then
        assertNotEquals(year1, year2);
    }

    @Test
    @DisplayName("toString должен возвращать строковое представление")
    void shouldReturnStringRepresentation() {
        // Given
        Year year = new Year(2024);

        // When
        String stringRepresentation = year.toString();

        // Then
        assertTrue(stringRepresentation.contains("2024"));
    }
}
