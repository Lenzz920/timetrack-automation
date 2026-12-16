package api;

import io.restassured.response.ValidatableResponse;

public class SessionsApi extends AuthenticatedClient {

    private static String toJson(SessionData sessionData) {
        return """
                {
                "date":"%s",
                "start":"%s",
                "end":"%s",
                "note":"%s",
                "categoryName":"%s"
                }
                """.formatted(sessionData.date(), sessionData.start(), sessionData.end(), sessionData.note(), sessionData.categoryName());
    }

    public SessionsApi(String cookie) {
        super(cookie);
    }

    public String createSession(SessionData sessionData) {
        return postSession(sessionData)
                .statusCode(200)
                .extract().path("id");
    }

    public String createSession() {
        return request()
                .body("""
                        {
                        "date":"2026-09-05",
                        "start":"09:00",
                        "end":"10:00",
                        "note":"to be deleted",
                        "categoryName":"study"
                        }
                        """)
                .post("/api/sessions")
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .extract().path("id");
    }

    public ValidatableResponse postSession(SessionData sessionData) {
        return postSessionRaw(toJson(sessionData));
    }

    public ValidatableResponse postSessionRaw(String body) {
        return request()
                .body(body)
                .post("/api/sessions/")
                .then()
                .log().ifValidationFails();
    }

    public ValidatableResponse deleteSession(String id) {
        return request()
                .delete("/api/sessions/{id}", id)
                .then()
                .log().ifValidationFails();
    }

    public ValidatableResponse getSession(String id) {
        return request()
                .get("/api/sessions/{id}", id)
                .then()
                .log().ifValidationFails();
    }

    public ValidatableResponse getAllSessions() {
        return request()
                .get("/api/data")
                .then()
                .log().ifValidationFails();
    }

    public ValidatableResponse updateSession(String id, SessionData sessionData) {
        return updateSessionRaw(id, toJson(sessionData));
    }

    public ValidatableResponse updateSessionRaw(String id, String body) {
        return request()
                .body(body)
                .put("/api/sessions/{id}", id)
                .then()
                .log().ifValidationFails();
    }

}
