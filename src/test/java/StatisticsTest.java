import api.SessionData;
import api.SessionsApi;
import org.junit.jupiter.api.BeforeAll;

import java.util.ArrayList;
import java.util.List;

import static api.AuthApi.login;
import static testdata.Accounts.OWNER_PASSWORD;
import static testdata.Accounts.STATISTICS_USERNAME;

public class StatisticsTest {

    static SessionsApi statisticsUser;

    @BeforeAll
    static void setUp() {
        statisticsUser = new SessionsApi(login(STATISTICS_USERNAME, OWNER_PASSWORD));

        List<String> sessionIds = new ArrayList<>(statisticsUser.getAllSessions().extract().path("$"));

        List<SessionData> dataset = List.of(
                new SessionData("2026-09-14", "09:00", "10:00", "note", "study")
        );

        dataset.forEach(statisticsUser::createSession);
    }

}