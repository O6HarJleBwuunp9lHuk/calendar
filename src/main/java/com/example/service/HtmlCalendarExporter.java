package com.example.service;

import com.example.domain.YearCalendar;
import com.example.domain.valueobjects.Month;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class HtmlCalendarExporter {
    private static final Logger logger = LogManager.getLogger(HtmlCalendarExporter.class);

    public String exportToHtml(YearCalendar calendar) {
        logger.info("Генерация HTML календаря для года: {}", calendar.getYear());

        StringBuilder html = new StringBuilder();
        html.append("""
            <!DOCTYPE html>
            <html lang='ru'>
            <head>
                <meta charset='UTF-8'>
                <style>
                    body { font-family: Arial, sans-serif; margin: 20px; }
                    .calendar { max-width: 1200px; margin: 0 auto; }
                    .year-header {
                        text-align: center;
                        color: #2c3e50;
                        margin-bottom: 30px;
                        font-size: 2.5em;
                    }
                    .months-grid {
                        display: grid;
                        grid-template-columns: repeat(3, 1fr);
                        gap: 20px;
                    }
                    .month {
                        background: #f8f9fa;
                        padding: 15px;
                        border-radius: 10px;
                        box-shadow: 0 2px 5px rgba(0,0,0,0.1);
                    }
                    .month-header {
                        text-align: center;
                        font-weight: bold;
                        margin-bottom: 10px;
                        color: #34495e;
                    }
                    .week-days, .days-grid {
                        display: grid;
                        grid-template-columns: repeat(7, 1fr);
                        gap: 2px;
                    }
                    .week-day, .day {
                        text-align: center;
                        padding: 5px;
                    }
                    .week-day {
                        font-weight: bold;
                        background: #3498db;
                        color: white;
                        border-radius: 3px;
                    }
                    .day {
                        background: white;
                        border-radius: 3px;
                    }
                    .day.weekend { background: #e74c3c; color: white; }
                    .leap-year-badge {
                        background: #e74c3c;
                        color: white;
                        padding: 5px 10px;
                        border-radius: 15px;
                        display: inline-block;
                        margin-left: 10px;
                    }
                </style>
            </head>
            <body>
                <div class='calendar'>

                    <div class='months-grid'>
            """);

        for (int month = 1; month <= 12; month++) {
            html.append(generateMonthHtml(calendar, month));
        }

        html.append("""
                    </div>
                </div>
            </body>
            </html>
            """);

        logger.debug("HTML календарь сгенерирован успешно");
        return html.toString();
    }

    private String generateMonthHtml(YearCalendar calendar, int monthValue) {
        StringBuilder monthHtml = new StringBuilder();
        Month month = new Month(monthValue);
        String monthName = month.getName();

        monthHtml.append("<div class='month'>")
            .append("<div class='month-header'>").append(monthName).append("</div>")
            .append("<div class='week-days'>")
            .append("<div class='week-day'>Пн</div>")
            .append("<div class='week-day'>Вт</div>")
            .append("<div class='week-day'>Ср</div>")
            .append("<div class='week-day'>Чт</div>")
            .append("<div class='week-day'>Пт</div>")
            .append("<div class='week-day'>Сб</div>")
            .append("<div class='week-day'>Вс</div>")
            .append("</div>")
            .append("<div class='days-grid'>");

        var yearMonth = java.time.YearMonth.of(calendar.getYear().value(), monthValue);
        var firstDay = yearMonth.atDay(1).getDayOfWeek();
        int offset = (firstDay.getValue() + 6) % 7;

        monthHtml.append("<div class='day'></div>".repeat(Math.max(0, offset)));

        for (int day = 1; day <= yearMonth.lengthOfMonth(); day++) {
            var date = yearMonth.atDay(day);
            boolean isWeekend = date.getDayOfWeek().getValue() >= 6;
            String dayClass = "day" + (isWeekend ? " weekend" : "");

            monthHtml.append("<div class='").append(dayClass).append("'>")
                .append(day)
                .append("</div>");
        }

        monthHtml.append("</div></div>");
        return monthHtml.toString();
    }

    public void saveToFile(YearCalendar calendar, String filename) throws IOException {
        logger.info("Сохранение HTML календаря в файл: {}", filename);
        String html = exportToHtml(calendar);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(html);
        }

        logger.info("HTML календарь сохранен в файл: {}", filename);
    }
}
