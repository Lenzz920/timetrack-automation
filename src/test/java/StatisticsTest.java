import api.SessionsApi;
import api.StatisticsApi;
import data.StatisticsDataset;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static api.AuthApi.login;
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

}