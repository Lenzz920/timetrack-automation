package data;

import api.SessionData;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatisticsDataset {

    private StatisticsDataset() {
    }

    public static final List<SessionData> SESSIONS = List.of(
            //last day of 2025 to  the start of Year boundary
            new SessionData("2025-12-31", "09:25", "10:00", "note", "study"),

            //first week of January
            new SessionData("2026-01-01", "09:00", "10:00", "note", "study"),
            new SessionData("2026-01-04", "09:00", "10:00", "note", "work"),

            //3 days of the second week of January
            // study: 144, work: 131, meeting; 2037, play: 29, total: 2341
            new SessionData("2026-01-05", "09:00", "09:20", "note", "study"), //20 study
            new SessionData("2026-01-05", "09:30", "09:35", "note", "study"), //5 study
            new SessionData("2026-01-05", "10:00", "10:42", "note", "work"), //42 work
            new SessionData("2026-01-05", "11:00", "23:59", "note", "meeting"), //779 meeting
            new SessionData("2026-01-05", "10:45", "10:53", "note", "play"), //8 play

            new SessionData("2026-01-08", "08:00", "09:20", "note", "study"), //80 study
            new SessionData("2026-01-08", "09:30", "09:35", "note", "study"), //5 study
            new SessionData("2026-01-08", "10:00", "10:44", "note", "work"), //44 work
            new SessionData("2026-01-08", "15:00", "23:59", "note", "meeting"), //539 meeting
            new SessionData("2026-01-08", "10:45", "10:53", "note", "play"), //8 play

            new SessionData("2026-01-11", "09:00", "09:25", "note", "study"), //25 study
            new SessionData("2026-01-11", "09:30", "09:39", "note", "study"), //9 study
            new SessionData("2026-01-11", "10:00", "10:45", "note", "work"), //45 work
            new SessionData("2026-01-11", "12:00", "23:59", "note", "meeting"), //811 meeting
            new SessionData("2026-01-11", "10:45", "10:58", "note", "play"), //13 play

            //every day of the third week of January, every day filled at maximum
            new SessionData("2026-01-12", "00:00", "23:59", "note", "study"),
            new SessionData("2026-01-13", "00:00", "23:59", "note", "work"),
            new SessionData("2026-01-14", "00:00", "23:59", "note", "meeting"),
            new SessionData("2026-01-15", "00:00", "23:59", "note", "play"),
            new SessionData("2026-01-16", "00:00", "23:59", "note", "study"),
            new SessionData("2026-01-17", "00:00", "23:59", "note", "work"),
            new SessionData("2026-01-18", "00:00", "23:59", "note", "meeting"),

            //fourth week of January is left out, to verify that there are no sessions for that period

            //fifth week of January
            new SessionData("2026-01-27", "09:15", "09:17", "note", "study"),
            new SessionData("2026-01-27", "09:52", "10:00", "note", "study"),
            new SessionData("2026-01-26", "09:00", "10:00", "note", "study"),
            new SessionData("2026-01-30", "11:00", "11:15", "note", "study"),
            new SessionData("2026-01-31", "02:00", "02:20", "note", "study"),

            //first day of February to test the end of Month boundary
            new SessionData("2026-02-01", "09:00", "10:00", "note", "study"),

            //last day of November to test the start of Month boundary
            new SessionData("2026-11-30", "09:25", "10:00", "note", "study"),

            //first week of December with 3 days
            new SessionData("2026-12-01", "09:00", "10:00", "note", "study"),
            new SessionData("2026-12-04", "09:00", "10:00", "note", "work"),
            new SessionData("2026-12-05", "08:00", "09:20", "note", "study"),
            new SessionData("2026-12-05", "09:30", "09:35", "note", "study"),
            new SessionData("2026-12-05", "10:20", "10:42", "note", "work"),
            new SessionData("2026-12-05", "13:00", "23:59", "note", "meeting"),
            new SessionData("2026-12-05", "10:48", "10:57", "note", "play"),

            //second week of December with 5 days
            new SessionData("2026-12-07", "09:00", "09:20", "note", "study"),
            new SessionData("2026-12-08", "09:30", "09:35", "note", "study"),
            new SessionData("2026-12-08", "10:00", "10:42", "note", "work"),
            new SessionData("2026-12-08", "11:00", "23:59", "note", "meeting"),
            new SessionData("2026-12-08", "10:45", "10:53", "note", "play"),
            new SessionData("2026-12-11", "09:00", "09:20", "note", "study"),
            new SessionData("2026-12-11", "09:30", "09:35", "note", "study"),
            new SessionData("2026-12-11", "10:00", "10:42", "note", "work"),
            new SessionData("2026-12-11", "11:00", "23:59", "note", "meeting"),
            new SessionData("2026-12-11", "10:45", "10:53", "note", "play"),
            new SessionData("2026-12-12", "00:00", "23:59", "note", "study"),
            new SessionData("2026-12-13", "00:00", "23:59", "note", "work"),

            // third week of December with 7 days filled up to their maximum
            //meeting:2878 study:2878 work:1439 play:2878 / total 10073
            new SessionData("2026-12-14", "00:00", "23:59", "note", "meeting"), //1439
            new SessionData("2026-12-15", "00:00", "23:59", "note", "play"), // 1439
            new SessionData("2026-12-16", "00:00", "23:59", "note", "study"), // 1439
            new SessionData("2026-12-17", "00:00", "23:59", "note", "work"), //1439
            new SessionData("2026-12-18", "00:00", "23:59", "note", "meeting"), //1439
            new SessionData("2026-12-19", "00:00", "23:59", "note", "play"), //1439
            new SessionData("2026-12-20", "00:00", "23:59", "note", "study"), //1439

            //fourth week of December is deliberately left out, in order to verify that no session statistics
            //are returned for that period

            //fifth week of December with 4 days, with inserting sessions in non-chronological order, to verify
            //that the order is not affecting the final result + end of Month boundary
            new SessionData("2026-12-28", "09:15", "09:17", "note", "study"),
            new SessionData("2026-12-28", "09:52", "10:00", "note", "study"),
            new SessionData("2026-12-26", "09:00", "10:00", "note", "study"),
            new SessionData("2026-12-30", "11:00", "11:15", "note", "study"),
            new SessionData("2026-12-31", "02:00", "02:20", "note", "study"),

            //first day of 2027 to test the end of Year boundary
            new SessionData("2027-01-01", "09:00", "10:00", "note", "study")
    );

    public static List<String> categories() {
        return SESSIONS.stream()
                .map(SessionData::categoryName)
                .distinct()
                .toList();
    }

    private static int minutes(SessionData session) {
        return (int) Duration.between(LocalTime.parse(session.start()),
                LocalTime.parse(session.end())).toMinutes();
    }

    public static Map<String, Integer> minutesByCategory(LocalDate from, LocalDate to) {
        Map<String, Integer> byCategory = new HashMap<>();
        categories().forEach(category -> byCategory.put(category, 0)); //every category starts with 0 minutes

        SESSIONS.stream() //Stream<SessionData>
                .filter(session -> {
                    LocalDate date = LocalDate.parse(session.date());
                    return !date.isBefore(from) && !date.isAfter(to); //from..to both included
                }) //Stream<SessionData>
                .forEach(session -> byCategory.merge(session.categoryName(), minutes(session), Integer::sum));
        return byCategory;
    }

    public static ExpectedDay expectedDay(LocalDate date) {
        return new ExpectedDay(date.toString(), minutesByCategory(date, date));
    }

}
