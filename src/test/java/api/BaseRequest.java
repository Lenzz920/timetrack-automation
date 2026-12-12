package api;

import config.Config;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseRequest {

    private BaseRequest() {
    }

    static {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    public static RequestSpecification request(String cookie) {
        RequestSpecification spec = given().baseUri(Config.BASE_URL)
                .contentType(ContentType.JSON);
        if (cookie != null) {
            spec.cookie("session", cookie);
        }
        return spec;
    }

}