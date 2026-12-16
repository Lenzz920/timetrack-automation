import api.SessionsApi;
import api.StatisticsApi;
import data.StatisticsDataset;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static api.AuthApi.login;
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

    @Test
    public void dayStatisticsForDateUnderTests() {
        statistics.getDay("2026-01-05").extract().response().prettyPrint();
    }

}