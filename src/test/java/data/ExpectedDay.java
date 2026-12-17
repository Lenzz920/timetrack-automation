package data;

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
}