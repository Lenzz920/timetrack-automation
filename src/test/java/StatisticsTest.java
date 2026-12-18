import api.SessionsApi;
import api.StatisticsApi;
import data.ExpectedDay;
import data.StatisticsDataset;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static api.AuthApi.login;
import static data.StatisticsDataset.minutesByCategory;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static testdata.Accounts.OWNER_PASSWORD;
import static testdata.Accounts.STATISTICS_USERNAME;

public class StatisticsTest {

    static SessionsApi sessions;
    static StatisticsApi statistics;

    @BeforeAll
    static void setUp() {
        String cookie = login(STATISTICS_USERNAME, OWNER_PASSWORD);
        sessions = new SessionsApi(cookie);
        statistics = new StatisticsApi(cookie);
        assertEquals(STATISTICS_USERNAME, sessions.whoAmI().then().extract().path("username"),
                "It's not the statistics username, so those tests can't run");

        List<String> sessionIds = new ArrayList<>(sessions.getAllSessions().extract().path("sessions.id"));
        sessionIds.forEach(sessions::deleteSession);
        StatisticsDataset.SESSIONS.forEach(sessions::createSession);
    }

    static Stream<Arguments> days() {
        return Stream.of(
                // the date under test: all four categories
                Arguments.of("2026-01-05", Map.of("study", 25, "work", 42, "meeting", 779, "play", 8), 854),
                // a day with no sessions at all
                Arguments.of("2026-01-02", Map.of("study", 0, "work", 0, "meeting", 0, "play", 0), 0)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("days")
    public void dayStatisticsMatchTheDataset(String date, Map<String, Integer> expectedByCategory,
                                             int expectedTotal) {
        ValidatableResponse day = statistics.getDay(date).statusCode(200);

        Map<String, Integer> minutesByCategory = day.extract().path("byCategory");
        int totalMinutes = day.extract().path("total");

        assertAll("day statistics for " + date,
                () -> assertEquals("minutes", day.extract().path("unit"), "Units are not minutes"),
                () -> assertEquals(date, day.extract().path("date"), "Mismatch between expected and actual date"),
                () -> assertEquals(expectedTotal, totalMinutes, "Total minutes are different than expected"),
                () -> assertEquals(expectedByCategory, minutesByCategory, "Minutes per category"));
    }

    @Disabled("No validation is done on invalid dates, and the endpoint returns 200")
    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {"2026-12-32", "2026-13-01", "2026-02-30", "08-12-2026"})
    public void dayStatisticsRejectsInvalidDates(String date) {
        statistics.getDay(date).statusCode(400);
    }

    static Stream<Arguments> week() {
        LocalDate monday = LocalDate.of(2026, 1, 5);
        LocalDate sunday = monday.plusDays(6);
        Map<String, Integer> weekMinutes = minutesByCategory(monday, sunday);

        return Stream.of(
                Arguments.of(
                        monday.toString(),
                        sunday.toString(),
                        weekMinutes,
                        weekMinutes.values().stream().mapToInt(Integer::intValue).sum(),
                        monday.datesUntil(sunday.plusDays(1))
                                .map(StatisticsDataset::expectedDay)
                                .map(ExpectedDay::asMap)
                                .toList()));
    }


    @ParameterizedTest(name = "{0}")
    @MethodSource("week")
    public void weekStatisticMatchTheDataset(String expectedWeekStart, String expectedWeekEnd,
                                             Map<String, Integer> expectedByCategory,
                                             int expectedTotalTime,
                                             List<Map<String, Object>> expectedDays) {
        ValidatableResponse week = statistics.getWeek(expectedWeekStart);
        week.statusCode(200);

        Map<String, Integer> totalMinutesByCategory = week.extract().path("byCategory");
        int totalMinutesPerWeek = week.extract().path("total");
        List<Map<String, Object>> days = week.extract().path("days");

        assertAll("week statistics for week start:" + expectedWeekStart + " week end:" + expectedWeekEnd,
                () -> assertEquals("minutes", week.extract().path("unit"), "Units are not minutes"),
                () -> assertEquals(expectedWeekStart, week.extract().path("weekStart"), "Week start date is different"),
                () -> assertEquals(expectedWeekEnd, week.extract().path("weekEnd"), "Week end date is different"),
                () -> assertEquals(expectedTotalTime, totalMinutesPerWeek, "Total minutes do not match"),
                () -> assertEquals(expectedByCategory, totalMinutesByCategory, "Mismatch between minutes by category"),
                () -> assertEquals(expectedDays, days, "Days: date, minutes per category, total"));
    }

    @Disabled("No validation is done on the endpoint, so it returns 200 for non Monday dates")
    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {"2026-01-06", "2026-01-11"})
    public void weekStatisticsRejectsNonMondayDates(String date) {
        statistics.getWeek(date).statusCode(400);
    }

    @Disabled("No validation is done on the endpoint, so it returns 200 for invalid dates")
    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {"2026-13-01", "2026-02-30"})
    public void weekStatisticsRejectsInvalidDate(String date) {
        statistics.getWeek(date).statusCode(400);
    }

    @ParameterizedTest(name = "{0}")
    @ValueSource(strings = {"05-01-2026"})
    public void weekStatisticsRejectsInvalidLayout(String date) {
        statistics.getWeek(date).statusCode(400);
    }

    static Stream<Arguments> month() {
        LocalDate monthStart = LocalDate.of(2026, 1, 1);
        LocalDate monthEnd = LocalDate.of(2026, 1, 31);
        LocalDate gridStart = monthStart.minusDays(3);
        LocalDate gridEnd = monthEnd.plusDays(1);
        Map<String, Integer> monthMinutesByCategory = minutesByCategory(monthStart, monthEnd);
        List<Map<String, Object>> daysOfMonth = gridStart.datesUntil(gridEnd.plusDays(1))
                .map(StatisticsDataset::expectedDay)
                .map(day -> day.asMonthDay(monthStart, monthEnd))
                .toList();

        return Stream.of(
                Arguments.of(
                        monthStart.getYear(),
                        monthStart.getMonthValue(),
                        monthStart.toString(),
                        monthEnd.toString(),
                        gridStart.toString(),
                        gridEnd.toString(),
                        monthMinutesByCategory,
                        monthMinutesByCategory.values()
                                .stream()
                                .mapToInt(Integer::intValue)
                                .sum(),
                        daysOfMonth));
    }

    @ParameterizedTest(name = "{0}-{1}")
    @MethodSource("month")
    public void monthStatisticsMatchTheDataset(int expectedYear,
                                               int expectedMonthNumber,
                                               String expectedMonthStartDate,
                                               String expectedMonthEndDate,
                                               String expectedGridStart,
                                               String expectedGridEnd,
                                               Map<String, Integer> expectedMonthMinutesByCategory,
                                               int expectedTotalMonthMinutes,
                                               List<Map<String, Object>> expectedGridDays
    ) {
        ValidatableResponse actualMonthResponse = statistics.getMonth(expectedYear, expectedMonthNumber);
        actualMonthResponse.statusCode(200);

        int actualYear = actualMonthResponse.extract().path("year");
        int actualMonth = actualMonthResponse.extract().path("month");
        String actualMonthStartDate = actualMonthResponse.extract().path("monthStart");
        String actualMonthEndDate = actualMonthResponse.extract().path("monthEnd");
        String actualGridStartDate = actualMonthResponse.extract().path("gridStart");
        String actualGridEndDate = actualMonthResponse.extract().path("gridEnd");
        String actualUnit = actualMonthResponse.extract().path("unit");
        Map<String, Integer> actualMinutesByCategory = actualMonthResponse.extract().path("byCategory");
        int actualTotalTime = actualMonthResponse.extract().path("total");
        List<Map<String, Object>> actualGridDays = actualMonthResponse.extract().path("days");

        assertAll("month statistics for year: " + expectedYear + " and month: " + expectedMonthNumber,
                () -> assertEquals(expectedYear, actualYear, "Year mismatch"),
                () -> assertEquals(expectedMonthNumber, actualMonth, "Month mismatch"),
                () -> assertEquals(expectedMonthStartDate, actualMonthStartDate, "Month start date mismatch"),
                () -> assertEquals(expectedMonthEndDate, actualMonthEndDate, "Month end date mismatch"),
                () -> assertEquals(expectedGridStart, actualGridStartDate, "Grid start date mismatch"),
                () -> assertEquals(expectedGridEnd, actualGridEndDate, "Grid end date mismatch"),
                () -> assertEquals("minutes", actualUnit, "Units mismatch"),
                () -> assertEquals(expectedMonthMinutesByCategory, actualMinutesByCategory, "Mismatch between minutes per category"),
                () -> assertEquals(expectedTotalMonthMinutes, actualTotalTime, "Total time mismatch"),
                () -> assertEquals(expectedGridDays, actualGridDays, "Grid days mismatch"));
    }
}