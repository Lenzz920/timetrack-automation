package data;

import java.time.LocalDate;
import java.util.Map;

public record ExpectedDay(String date, Map<String, Integer> byCategory) {

    // the minutes for the whole day, from its breakdown
    public int total() {
        return byCategory.values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    // the same shape as one entry in the response's "days" list
    public Map<String, Object> asMap() {
        return Map.of("date", date, "byCategory", byCategory, "total", total());
    }

    public Map<String, Object> asMonthDay(LocalDate monthStart, LocalDate monthEnd) {
        LocalDate day = LocalDate.parse(date);
        boolean inMonth = !day.isBefore(monthStart) && !day.isAfter(monthEnd);
        return Map.of("date", date, "inMonth", inMonth, "byCategory", byCategory, "total", total());
    }
}