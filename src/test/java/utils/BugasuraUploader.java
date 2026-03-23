//package utils;
//
//import java.io.*;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.nio.file.Files;
//
//public class BugasuraUploader {
//
//	private static final String API_KEY = "7704e6e27aca1b86484e7500af5c82baf842307a";
//	private static final String TEAM_ID = "129957";
//	private static final String PROJECT_ID = "129944";
//	private static final String TEST_RUN_ID = "26950";
//
//    public static void 	uploadResult() {
//
//        try {
//
//            File file = new File("test-output/testng-results.xml");
//
//            if (!file.exists()) {
//                System.out.println("XML file not found!");
//                return;
//            }
//
//            String boundary = "----BugasuraBoundary" + System.currentTimeMillis();
//            System.out.println(boundary);
//
//            URL url = new URL("https://my.bugasura.io/api/v2/test-runs/upload");
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//
//            connection.setRequestMethod("POST");
//            connection.setDoOutput(true);
//            connection.setRequestProperty("Content-Type",
//                    "multipart/form-data; boundary=" + boundary);
//
//            OutputStream output = connection.getOutputStream();
//            PrintWriter writer =
//                    new PrintWriter(new OutputStreamWriter(output, "UTF-8"), true);
//
//            // File
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"")
//                    .append(file.getName()).append("\"\r\n");
//            writer.append("Content-Type: application/xml\r\n\r\n");
//            writer.flush();
//            Files.copy(file.toPath(), output);
//            output.flush();
//            writer.append("\r\n");
//
//            // API KEY
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"api_key\"\r\n\r\n");
//            writer.append(API_KEY).append("\r\n");
//
//            // TEAM ID
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"team_id\"\r\n\r\n");
//            writer.append(TEAM_ID).append("\r\n");
//
//            // PROJECT ID
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"project_id\"\r\n\r\n");
//            writer.append(PROJECT_ID).append("\r\n");
//
//            // EXECUTION RUN ID
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"testrun_id\"\r\n\r\n");
//            writer.append(TEST_RUN_ID).append("\r\n");
//
//            // SERVER
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"server\"\r\n\r\n");
//            writer.append("live").append("\r\n");
//
//            writer.append("--").append(boundary).append("--\r\n");
//            writer.close();
//
//         // Get response code
//         int responseCode = connection.getResponseCode();
//         System.out.println("Upload Response Code: " + responseCode);
//
//         //  Read response body (IMPORTANT)
////         InputStream responseStream;
////
////         if (responseCode >= 200 && responseCode < 400) {
////             responseStream = connection.getInputStream();
////         } else {
////             responseStream = connection.getErrorStream();
////         }
////
////         BufferedReader br = new BufferedReader(
////                 new InputStreamReader(responseStream));
////
////         String line;
////         while ((line = br.readLine()) != null) {
////             System.out.println("Server Response: " + line);
////         }
////         br.close();
//
//         connection.disconnect();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}







//
//package utils;
//
//import java.io.*;
//import java.net.HttpURLConnection;
//import java.net.URL;
//import java.nio.file.Files;
//
//public class BugasuraUploader {
//
//    private static final String API_KEY = "7704e6e27aca1b86484e7500af5c82baf842307a"; // regenerate
//    private static final String TEAM_ID = "98109";
//    private static final String PROJECT_ID = "129944";
//    private static final String TEST_RUN_ID = "146942";
//
//    public static void uploadResult() {
//
//        String boundary = "----BugasuraBoundary" + System.currentTimeMillis();
//        File file = new File("test-output/testng-results.xml");
//
//        if (!file.exists()) {
//            System.out.println("❌ testng-results.xml not found!");
//            return;
//        }
//
//        try {
//            URL url = new URL("https://my.bugasura.io/api/v1/UPLOAD_RESULTS");
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//
//            connection.setRequestMethod("POST");
//            connection.setDoOutput(true);
//
//            connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
//            connection.setRequestProperty("Accept", "application/json");
//
//            OutputStream output = connection.getOutputStream();
//            PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, "UTF-8"), true);
//
//            // ===== FILE =====
//            writer.append("--").append(boundary).append("\r\n");
//            writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"")
//                    .append(file.getName()).append("\"\r\n");
//            writer.append("Content-Type: application/xml\r\n\r\n");
//            writer.flush();
//
//            Files.copy(file.toPath(), output);
//            output.flush();
//            writer.append("\r\n");
//            writer.flush();
//
//            // ===== PARAMETERS =====
//            addField(writer, boundary, "api_key", API_KEY);
//            addField(writer, boundary, "team_id", TEAM_ID);
//            addField(writer, boundary, "project_id", PROJECT_ID);
//            addField(writer, boundary, "testrun_id", TEST_RUN_ID);
//            addField(writer, boundary, "server", "live");
//
//            // ===== END =====
//            writer.append("--").append(boundary).append("--").append("\r\n");
//            writer.close();
//
//            int responseCode = connection.getResponseCode();
//            System.out.println("Response Code: " + responseCode);
//
//            BufferedReader reader = new BufferedReader(
//                    new InputStreamReader(
//                            responseCode >= 200 && responseCode < 400
//                                    ? connection.getInputStream()
//                                    : connection.getErrorStream()
//                    )
//            );
//
//            String line;
//            while ((line = reader.readLine()) != null) {
//                System.out.println(line);
//            }
//
//            reader.close();
//            connection.disconnect();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    private static void addField(PrintWriter writer, String boundary, String name, String value) {
//        writer.append("--").append(boundary).append("\r\n");
//        writer.append("Content-Disposition: form-data; name=\"")
//                .append(name).append("\"\r\n\r\n");
//        writer.append(value).append("\r\n");
//        writer.flush();
//    }
//}





package utils;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;

public class BugasuraUploader {

    private static final String API_KEY = "7704e6e27aca1b86484e7500af5c82baf842307a"; 
    private static final String TEAM_ID = "129957";   
    private static final String PROJECT_ID = "129944"; 
    private static final String TEST_RUN_ID = "26950"; 

    public static void uploadResult() {
        File file = new File("test-output/testng-results.xml");
        if (!file.exists()) {
            System.out.println("❌ testng-results.xml not found!");
            return;
        }

        String boundary = "----BugasuraBoundary" + System.currentTimeMillis();

        try {
            URL url = new URL("https://my.bugasura.io/api/v2/test-runs/upload");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
            connection.setRequestProperty("Accept", "application/json"); // force JSON response

            OutputStream output = connection.getOutputStream();
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(output, "UTF-8"), true);

            // ===== FILE =====
            writer.append("--").append(boundary).append("\r\n");
            writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"")
                  .append(file.getName()).append("\"\r\n");
            writer.append("Content-Type: application/xml\r\n\r\n");
            writer.flush();
            Files.copy(file.toPath(), output);
            output.flush();
            writer.append("\r\n");

            // ===== PARAMETERS =====
            addField(writer, boundary, "api_key", API_KEY);
            addField(writer, boundary, "team_id", TEAM_ID);
            addField(writer, boundary, "project_id", PROJECT_ID);
            addField(writer, boundary, "testrun_id", TEST_RUN_ID);
            addField(writer, boundary, "server", "live");

            // ===== END =====
            writer.append("--").append(boundary).append("--\r\n");
            writer.close();

            int responseCode = connection.getResponseCode();
            System.out.println("Upload Response Code: " + responseCode);

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                    responseCode >= 200 && responseCode < 400
                        ? connection.getInputStream()
                        : connection.getErrorStream()
                )
            );

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line).append("\n");
            }

            reader.close();
            connection.disconnect();

            System.out.println("Server Response: " + response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void addField(PrintWriter writer, String boundary, String name, String value) {
        writer.append("--").append(boundary).append("\r\n");
        writer.append("Content-Disposition: form-data; name=\"").append(name).append("\"\r\n\r\n");
        writer.append(value).append("\r\n");
        writer.flush();
    }
}
































