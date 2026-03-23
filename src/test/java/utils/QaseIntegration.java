package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class QaseIntegration {

    static String TOKEN = "1715c89a67c7447e2dc8f3464691cf9df554b9fcd34ef6c847172d2aa7cff86a";
    static String PROJECT_CODE = "AUTOMATION";
    static int RUN_ID = 1;   // <-- Replace with your run id

    public static void updateResult(int caseId, String status) {

        int statusId = status.equalsIgnoreCase("passed") ? 1 : 5;

        String body = "{\n" +
                "  \"case_id\": " + caseId + ",\n" +
                "  \"status\": \"" + status + "\"\n" +
                "}";
        RestAssured
                .given()
                .header("Token", TOKEN)
                .contentType(ContentType.JSON)
                .body(body)
                .post("https://api.qase.io/v1/result/" + PROJECT_CODE + "/" + RUN_ID)
                .then()
                .log().all()
                .statusCode(200);
    }
}