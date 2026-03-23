package utils;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class BugasuraBugCreator {

    private static final String API_KEY = "7704e6e27aca1b86484e7500af5c82baf842307a";

    public static void createBug(String testName) {

        try {

            URL url = new URL("https://api.bugasura.io/issues/add");

            HttpURLConnection connection =
                    (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setDoOutput(true);

            connection.setRequestProperty("Authorization",
                    "Basic " + API_KEY);

            String data =
                    "team_id=98109" +
                    "&sprint_id=146941" +
                    "&summary=Test Failed: " + testName +
                    "&description=Automation test failure" +
                    "&issue_type=BUG";

            OutputStream os = connection.getOutputStream();
            os.write(data.getBytes());
            os.flush();

            int responseCode = connection.getResponseCode();

            System.out.println("Bug created: " + responseCode);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}	