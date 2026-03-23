package utils;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;

public class TestResultParser {

    public static void parseResults() {

        try {

            File file = new File("test-output/testng-results.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document document = builder.parse(file);

            NodeList testMethods =
                    document.getElementsByTagName("test-method");

            for (int i = 0; i < testMethods.getLength(); i++) {

                Element method = (Element) testMethods.item(i);

                String name = method.getAttribute("name");
                String status = method.getAttribute("status");

                if (status.equals("FAIL")) {

                    System.out.println("Failed Test: " + name);

                    BugasuraBugCreator.createBug(name);

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}