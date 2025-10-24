package com.example.domain;

import com.example.domain.valueobjects.Year;
import com.example.domain.valueobjects.Month;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

public class YearCalendar {
    private static final Logger logger = LogManager.getLogger(YearCalendar.class);
    private final Year year;
    private final CalendarType type;
    private final Map<YearMonth, DayOfWeek[]> months;

    public YearCalendar(Year year) {
        logger.info("Создание календаря для года: {}", year.value());
        this.year = year;
        this.type = CalendarType.fromYear(year);
        this.months = generateCalendar(year.value());
        logger.info("Календарь создан: {} год ({}), начинается с {}",
            year.value(), type, getFirstDayOfYear());
    }

    private Map<YearMonth, DayOfWeek[]> generateCalendar(int year) {
        logger.debug("Генерация календаря для года: {}", year);
        Map<YearMonth, DayOfWeek[]> calendar = new HashMap<>();
        int[] daysInMonths = {31, this.type == CalendarType.LEAP_YEAR ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        DayOfWeek currentDay = LocalDate.of(year, 1, 1).getDayOfWeek();

        for (int monthValue = 1; monthValue <= 12; monthValue++) {
            Month month = new Month(monthValue);
            YearMonth yearMonth = YearMonth.of(year, monthValue);
            int daysInMonth = daysInMonths[monthValue - 1];
            DayOfWeek[] days = new DayOfWeek[daysInMonth];

            for (int day = 0; day < daysInMonth; day++) {
                days[day] = currentDay;
                currentDay = currentDay.plus(1);
            }

            calendar.put(yearMonth, days);
            logger.trace("Сгенерирован месяц: {} ({}), дней: {}",
                month.getName(), monthValue, daysInMonth);
        }

        logger.debug("Календарь сгенерирован: {} месяцев", calendar.size());
        return calendar;
    }

    public void display() {
        logger.info("Отображение календаря для года: {}", year.value());

        System.out.println("Calendar for " + year.value() + " year (" +
            (type == CalendarType.LEAP_YEAR ? "Leap" : "Common") + ")");
        System.out.println("=" + "=".repeat(50));

        int totalDays = 0;

        for (int monthValue = 1; monthValue <= 12; monthValue++) {
            Month month = new Month(monthValue);
            YearMonth yearMonth = YearMonth.of(year.value(), monthValue);
            DayOfWeek[] days = months.get(yearMonth);

            System.out.printf("\n%s %d:\n", month.getName(), year.value());
            System.out.println("Mo Tu We Th Fr Sa Su");

            DayOfWeek firstDay = days[0];
            int offset = firstDay.getValue() - 1;

            for (int i = 0; i < offset; i++) {
                System.out.print("   ");
            }

            for (int day = 0; day < days.length; day++) {
                System.out.printf("%2d ", day + 1);

                if ((day + offset + 1) % 7 == 0) {
                    System.out.println();
                }
            }

            if ((days.length + offset) % 7 != 0) {
                System.out.println();
            }

            totalDays += days.length;
            System.out.println();
        }

        logger.debug("Отображение завершено: {} дней в году", totalDays);
    }

    public Year getYear() {
        return year;
    }

    public CalendarType getType() {
        return type;
    }

    public DayOfWeek getFirstDayOfYear() {
        DayOfWeek firstDay = months.get(YearMonth.of(year.value(), 1))[0];
        logger.trace("Получен первый день года {}: {}", year.value(), firstDay);
        return firstDay;
    }

    @Override
    public String toString() {
        return String.format("YearCalendar{year=%d, type=%s, firstDay=%s}",
            year.value(), type, getFirstDayOfYear());
    }
}
