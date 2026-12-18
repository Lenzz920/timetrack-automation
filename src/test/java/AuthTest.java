import api.AuthApi;
import api.SessionsApi;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import testdata.Accounts;

import java.util.stream.Stream;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static testdata.Accounts.OWNER_PASSWORD;
import static testdata.Accounts.OWNER_USERNAME;

public class AuthTest {

    static Stream<Arguments> wrongLogins() {
        return Stream.of(
                Arguments.of("invalidUser", OWNER_PASSWORD),              // an account that doesn't exist
                Arguments.of(Accounts.OWNER_USERNAME, "@!F(&*@!YFN(@!"),    // a real account, wrong password
                Arguments.of("", ""));                            // both empty
    }

    @ParameterizedTest
    @MethodSource("wrongLogins")
    void negativeLoginTestsFail(String username, String password) {
        Response loginResponse = AuthApi.loginResponse(username, password);
        assertEquals(401, loginResponse.getStatusCode());
        assertEquals("Invalid username or password.", loginResponse.path("error"));

    }

    @Test
    void positiveLoginTestSavesCookie() {
        Response loginResponse = AuthApi.loginResponse(OWNER_USERNAME, OWNER_PASSWORD);
        assertEquals(200, loginResponse.getStatusCode());
        assertNotNull(loginResponse.cookie("session"));

        SessionsApi validUser = new SessionsApi(loginResponse.cookie("session"));
        Response me = validUser.whoAmI();
        assertEquals(200, me.getStatusCode());
        assertEquals(OWNER_USERNAME, me.path("username"));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "invalid cookie, invalidCookie",
            "no cookie,"
    })
    void invalidOrMissingCookieIsNotAccepted(String caseName, String cookie) {
        SessionsApi notLoggedInUser = new SessionsApi(cookie);
        Response response = notLoggedInUser.whoAmI();
        assertEquals(401, response.getStatusCode());
        assertEquals("Not logged in.", response.body().path("error"));
    }

    @Test
    void logoutEraseCookie() {
        //login and save the cookie
        String cookie = AuthApi.login(OWNER_USERNAME, OWNER_PASSWORD);

        //create a session to perform whoAmI
        SessionsApi me = new SessionsApi(cookie);

        me
                .whoAmI()
                .then()
                .statusCode(200)
                .body("username", equalTo(OWNER_USERNAME));

        //logout, verify status and message
        AuthApi.logout(cookie)
                .statusCode(200)
                .body("ok", equalTo(true));

        //whoAmI with the cookie from the login -> 401, Not logged in
        me
                .whoAmI()
                .then()
                .statusCode(401)
                .body("error", equalTo("Not logged in."));
    }

}
