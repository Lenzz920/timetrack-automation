import api.SessionData;
import api.SessionsApi;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static api.AuthApi.login;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static testdata.Accounts.OWNER_PASSWORD;
import static testdata.Accounts.STATISTICS_USERNAME;

public class StatisticsTest {

    static SessionsApi statisticsUser;

    @BeforeAll
    static void setUp() {
        statisticsUser = new SessionsApi(login(STATISTICS_USERNAME, OWNER_PASSWORD));
        assertEquals(STATISTICS_USERNAME, statisticsUser.whoAmI().then().extract().path("username"),
                "It's not the statistics username, so those tests can't run");

        List<String> sessionIds = new ArrayList<>(statisticsUser.getAllSessions().extract().path("sessions.id"));
        sessionIds.forEach(statisticsUser::deleteSession);

        List<SessionData> dataset = List.of(
                //last day of 2025 to  the start of Year boundary
                new SessionData("2025-12-31", "09:25", "10:00", "note", "study"),

                //first week of January
                new SessionData("2026-01-01", "09:00", "10:00", "note", "study"),
                new SessionData("2026-01-04", "09:00", "10:00", "note", "work"),

                //3 days of the second week of January
                new SessionData("2026-01-05", "09:00", "09:20", "note", "study"),
                new SessionData("2026-01-05", "09:30", "09:35", "note", "study"),
                new SessionData("2026-01-05", "10:00", "10:42", "note", "work"),
                new SessionData("2026-01-05", "11:00", "23:59", "note", "meeting"),
                new SessionData("2026-01-05", "10:45", "10:53", "note", "play"),
                new SessionData("2026-01-08", "09:00", "09:20", "note", "study"),
                new SessionData("2026-01-08", "09:30", "09:35", "note", "study"),
                new SessionData("2026-01-08", "10:00", "10:42", "note", "work"),
                new SessionData("2026-01-08", "11:00", "23:59", "note", "meeting"),
                new SessionData("2026-01-08", "10:45", "10:53", "note", "play"),
                new SessionData("2026-01-11", "09:00", "09:20", "note", "study"),
                new SessionData("2026-01-11", "09:30", "09:35", "note", "study"),
                new SessionData("2026-01-11", "10:00", "10:42", "note", "work"),
                new SessionData("2026-01-11", "11:00", "23:59", "note", "meeting"),
                new SessionData("2026-01-11", "10:45", "10:53", "note", "play"),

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
                new SessionData("2026-12-14", "00:00", "23:59", "note", "meeting"),
                new SessionData("2026-12-15", "00:00", "23:59", "note", "play"),
                new SessionData("2026-12-16", "00:00", "23:59", "note", "study"),
                new SessionData("2026-12-17", "00:00", "23:59", "note", "work"),
                new SessionData("2026-12-18", "00:00", "23:59", "note", "meeting"),
                new SessionData("2026-12-19", "00:00", "23:59", "note", "play"),
                new SessionData("2026-12-20", "00:00", "23:59", "note", "study"),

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

        dataset.forEach(statisticsUser::createSession);
    }

    @Test
    public void dayStatisticsForDateUnderTests() {
    }

}