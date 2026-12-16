package api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthenticatedClient {
    private final String cookie;

    public AuthenticatedClient(String cookie) {
        this.cookie = cookie;
    }

    protected RequestSpecification request() {
        return BaseRequest.request(cookie);
    }

    public Response whoAmI() {
        return request().get("/api/auth/me");
    }
}
