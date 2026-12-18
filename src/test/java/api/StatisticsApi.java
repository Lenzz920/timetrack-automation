package api;

import io.restassured.response.ValidatableResponse;

import java.util.Map;

public class StatisticsApi extends AuthenticatedClient{

    public StatisticsApi(String cookie){
        super(cookie);
    }

    public ValidatableResponse getDay(String date) {
        return request()
                .get("/api/stats/day/{date}",date)
                .then();
    }

    public ValidatableResponse getWeek(String weekStart) {
        return request()
                .get("/api/stats/week/{weekStart}",weekStart)
                .then();
    }

    public ValidatableResponse getMonth(String year, String month) {
        return request()
                .get("/api/stats/month/{year}/{month}",year, month)
                .then();
    }

    public ValidatableResponse getMonth(int year, int month) {
        return request()
                .get("/api/stats/month/{year}/{month}",year, month)
                .then();
    }

    public ValidatableResponse getYear(String year) {
        return request()
                .get("/api/stats/year/{year}",year)
                .then();
    }

    public ValidatableResponse getStatsCompare(Map<String, ?> params) {
        return request()
                .queryParams(params)
                .get("/api/stats/compare")
                .then();
    }
}
