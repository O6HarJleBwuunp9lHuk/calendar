package com.example;

import com.example.domain.YearCalendar;
import com.example.domain.valueobjects.Year;
import com.example.service.HtmlCalendarExporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CalendarApplication {
    private static final Logger logger = LogManager.getLogger(CalendarApplication.class);

    public static void main(String[] args) {

        HtmlCalendarExporter htmlExporter = new HtmlCalendarExporter();
        new java.io.File("logs");

        logger.info("Запуск календарного приложения");

        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
            logger.info("Инициализация пользовательского интерфейса");
            System.out.println("Starting calendar application");

            Year year = readValidYear(scanner);

            logger.info("Создание календаря для года: {}", year.value());

            YearCalendar calendar = new YearCalendar(year);

            htmlExporter.saveToFile(calendar, "calendar-" + year.value() + ".html");
            System.out.println("Calendar saved to calendar" + year.value() + ".html");

            logger.debug("Календарь создан успешно, тип: {}", calendar.getType());
            calendar.display();

            logger.info("Календарь для года {} отображен успешно", year.value());

        } catch (Exception e) {
            logger.error("Неожиданная ошибка в приложении", e);
            System.out.println("An error occurred. Details in the log.");
        }

        System.out.println("\n" + "=".repeat(60));
        logger.info("Приложение завершило работу");
    }

    private static Year readValidYear(java.util.Scanner scanner) {
        while (true) {
            System.out.print("Enter year (after 1600): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
                continue;
            }

            if (!input.matches("\\d+")) {
                System.out.println("Year must contain only digits. Please try again.");
                continue;
            }

            try {
                int rawYear = Integer.parseInt(input);
                Year year = new Year(rawYear);
                logger.debug("Пользователь ввел корректный год: {}", year.value());
                return year;

            } catch (NumberFormatException e) {
                System.out.println("Invalid year format. Please enter an integer.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
