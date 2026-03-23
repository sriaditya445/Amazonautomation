//package utils;
//
//import io.restassured.RestAssured;
//import io.restassured.http.ContentType;
//import io.restassured.response.Response;
//
//import java.util.Scanner;
//
//public class QaseFullIntegration {
//
//    static String TOKEN = "1715c89a67c7447e2dc8f3464691cf9df554b9fcd34ef6c847172d2aa7cff86a";
//    static String BASE_URL = "https://api.qase.io/v1";
//
//    static Scanner sc = new Scanner(System.in);
//
//    static String projectCode;
//    static int suiteId;
//    static int runId;
//
//    public static void main(String[] args) {
//
//        RestAssured.baseURI = BASE_URL;
//
//        while (true) {
//
//            System.out.println("\n========= QASE MENU =========");
//            System.out.println("1 Create Project");
//            System.out.println("2 Create Scenario");
//            System.out.println("3 Create Test Case");
//            System.out.println("4 Show All Test Cases");
//            System.out.println("5 Update Test Case");
//            System.out.println("6 Delete Test Case");
//            System.out.println("7 Create Test Run");
//            System.out.println("8 Show Test Result Count");
//            System.out.println("9 Exit");
//            System.out.println("enter your choice");
//            int choice = sc.nextInt();
//            
//
//            switch (choice) {
//
//                case 1:
//                    createProject();
//                    break;
//
//                case 2:
//                    createScenario();
//                    break;
//
//                case 3:
//                    createTestCase();
//                    break;
//
//                case 4:
//                    getAllTestCases();
//                    break;
//
//                case 5:
//                    updateTestCase();
//                    break;
//
//                case 6:
//                    deleteTestCase();
//                    break;
//
//                case 7:
//                    createTestRun();
//                    break;
//
//                case 8:
//                    getTestResults();
//                    break;
//
//                case 9:
//                    System.exit(0);
//            }
//
//        }
//    }
//
//    // =============================
//    // CREATE PROJECT
//    // =============================
//
//    public static void createProject() {
//
//        System.out.println("Enter Project Code:");
//        projectCode = sc.next();
//
//        System.out.println("Enter Project Title:");
//        String title = sc.next();
//
//        String body = "{\n" +
//                "\"code\":\"" + projectCode + "\",\n" +
//                "\"title\":\"" + title + "\"\n" +
//                "}";
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .post("/project");
//
//        res.then().log().all();
//
//        System.out.println("Project Created Successfully");
//    }
//
//    // =============================
//    // CREATE SCENARIO
//    // =============================
//
//    public static void createScenario() {
//
//        System.out.println("Enter Scenario Name:");
//        String title = sc.next();
//
//        String body = "{\n" +
//                "\"title\":\"" + title + "\"\n" +
//                "}";
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .post("/suite/" + projectCode);
//
//        res.then().log().all();
//
//        suiteId = res.jsonPath().getInt("result.id");
//
//        System.out.println("Scenario Created ID = " + suiteId);
//    }
//
//    // =============================
//    // CREATE TEST CASE
//    // =============================
//
//    public static void createTestCase() {
//
//        System.out.println("Enter Test Case Title:");
//        String title = sc.next();
//
//        String body = "{\n" +
//                "\"title\":\"" + title + "\",\n" +
//                "\"suite_id\":" + suiteId + "\n" +
//                "}";
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .post("/case/" + projectCode);
//
//        res.then().log().all();
//
//        System.out.println("Test Case Created");
//    }
//
//    // =============================
//    // GET ALL TEST CASES
//    // =============================
//
//    public static void getAllTestCases() {
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .get("/case/" + projectCode);
//
//        res.then().log().all();
//
//        int total = res.jsonPath().getInt("result.total");
//
//        System.out.println("Total Test Cases = " + total);
//    }
//
//    // =============================
//    // UPDATE TEST CASE
//    // =============================
//
//    public static void updateTestCase() {
//
//        System.out.println("Enter Test Case ID to Update:");
//        int caseId = sc.nextInt();
//
//        System.out.println("Enter New Title:");
//        String title = sc.next();
//
//        String body = "{\n" +
//                "\"title\":\"" + title + "\"\n" +
//                "}";
//
//        RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .patch("/case/" + projectCode + "/" + caseId)
//                .then()
//                .log().all();
//
//        System.out.println("Test Case Updated");
//    }
//
//    // =============================
//    // DELETE TEST CASE
//    // =============================
//
//    public static void deleteTestCase() {
//
//        System.out.println("Enter Test Case ID to Delete:");
//        int caseId = sc.nextInt();
//
//        RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .delete("/case/" + projectCode + "/" + caseId)
//                .then()
//                .log().all();
//
//        System.out.println("Test Case Deleted");
//    }
//
//    // =============================
//    // CREATE TEST RUN
//    // =============================
//
//    public static void createTestRun() {
//
//        String body = "{\n" +
//                "\"title\":\"Automation Run\"\n" +
//                "}";
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .contentType(ContentType.JSON)
//                .body(body)
//                .post("/run/" + projectCode);
//
//        res.then().log().all();
//
//        runId = res.jsonPath().getInt("result.id");
//
//        System.out.println("Run Created ID = " + runId);
//    }
//
//    // =============================
//    // GET TEST RESULTS
//    // =============================
//
//    public static void getTestResults() {
//
//        Response res = RestAssured
//                .given()
//                .header("Token", TOKEN)
//                .get("/result/" + projectCode + "/" + runId);
//
//        res.then().log().all();
//
//        int total = res.jsonPath().getInt("result.total");
//
//        System.out.println("Total Executed Test Cases = " + total);
//    }
//
//}
















package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;

public class QaseFullIntegration {

    static String TOKEN = "1715c89a67c7447e2dc8f3464691cf9df554b9fcd34ef6c847172d2aa7cff86a";

    static String BASE_URL = "https://api.qase.io/v1";

    public static void main(String[] args) {

        RestAssured.baseURI = BASE_URL;

        String projectCode = createProject();

        int suiteId = createScenario(projectCode);

        createTestCase(projectCode, suiteId);

    }

    // ==============================
    // CREATE PROJECT
    // ==============================

    public static String createProject() {

        JSONObject body = new JSONObject();
        body.put("code", "AUTO" + System.currentTimeMillis()%1000);
        body.put("title", "Automation Project");
        body.put("description", "Created using API");

        Response response = RestAssured
                .given()
                .header("Token", TOKEN)
                .contentType(ContentType.JSON)
                .body(body.toString())
                .post("/project");

        response.then().log().all();

        String projectCode = response.jsonPath().getString("result.code");

        System.out.println("Created Project Code : " + projectCode);

        return projectCode;
    }

    // ==============================
    // CREATE SCENARIO (SUITE)
    // ==============================

    public static int createScenario(String projectCode) {

        JSONObject body = new JSONObject();
        body.put("title", "Login Scenario");
        body.put("description", "Login related tests");

        Response response = RestAssured
                .given()
                .header("Token", TOKEN)
                .contentType(ContentType.JSON)
                .body(body.toString())
                .post("/suite/" + projectCode);

        response.then().log().all();

        int suiteId = response.jsonPath().getInt("result.id");

        System.out.println("Created Scenario ID : " + suiteId);

        return suiteId;
    }

    // ==============================
    // CREATE TEST CASE
    // ==============================

    public static void createTestCase(String projectCode, int suiteId) {

        JSONObject body = new JSONObject();
        body.put("title", "Verify Login Functionality");
        body.put("suite_id", suiteId);
        body.put("severity", 2);
        body.put("priority", 2);

        Response response = RestAssured
                .given()
                .header("Token", TOKEN)
                .contentType(ContentType.JSON)
                .body(body.toString())
                .post("/case/" + projectCode);

        response.then().log().all();

        int caseId = response.jsonPath().getInt("result.id");

        System.out.println("Created Test Case ID : " + caseId);
    }

}
























