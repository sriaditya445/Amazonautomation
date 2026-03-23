package PageObjects;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CalculatorSeleniumTest {

    static WebDriver driver;

    public static void main(String[] args) {

        launchBrowser();
        openCalculator();

        verifyPageTitle();
        verifyUI();
        verifyButtons();
        hoverOnButton();
        verifyInputNumbers();

        testAddition();
        testSubtraction();
        testMultiplication();
        testDivision();
        testDecimalOperation();
        testNegativeResult();
        testDivideByZero();

        clearScreen();
        rapidClickTest();

        closeBrowser();

        System.out.println("Execution Completed Successfully");
    }

    // =============================
    public static void launchBrowser() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Browser Launched");
    }

    public static void openCalculator() {

        driver.get("https://www.calculator.net/basic-calculator.html");

        System.out.println("Calculator Opened");
    }

    // =============================
    public static void verifyPageTitle() {

        if (driver.getTitle().contains("Calculator"))
            System.out.println("TC01 Calculator Launch Verified");
        else
            System.out.println("TC01 Failed");
    }

    public static void verifyUI() {

        try {
            WebElement display = driver.findElement(By.id("sciOutPut"));

            if (display.isDisplayed())
                System.out.println("TC02 UI Loaded");
        } catch (Exception e) {
            System.out.println("TC02 Failed");
        }
    }

    public static void verifyButtons() {

        List<WebElement> buttons =
                driver.findElements(By.xpath("//span"));

        System.out.println("TC03 Buttons Found: " + buttons.size());
    }

    public static void hoverOnButton() {

        try {
            Actions act = new Actions(driver);

            WebElement btn =
                    driver.findElement(By.xpath("//span[text()='5']"));

            act.moveToElement(btn).perform();

            System.out.println("TC04 Hover Action Done");

        } catch (Exception e) {
            System.out.println("TC04 Failed");
        }
    }

    public static void verifyInputNumbers() {

        try {

            click("1");
            click("2");
            click("3");

            System.out.println("TC05 Numbers Entered");

        } catch (Exception e) {

            System.out.println("TC05 Failed");

        }

        clearScreen();
    }

    // =============================
    // CALCULATOR OPERATIONS

    public static void testAddition() {

        try {

            click("5");
            click("+");
            click("5");
            click("=");

            printResult("TC15 Addition");

        } catch (Exception e) {

            System.out.println("TC15 Failed");

        }

        clearScreen();
    }

    public static void testSubtraction() {

        try {

            click("8");
            click("−");
            click("3");
            click("=");

            printResult("TC16 Subtraction");

        } catch (Exception e) {

            System.out.println("TC16 Failed");

        }

        clearScreen();
    }

    public static void testMultiplication() {

        try {

            click("4");
            click("×");
            click("5");
            click("=");

            printResult("TC17 Multiplication");

        } catch (Exception e) {

            System.out.println("TC17 Failed");

        }

        clearScreen();
    }

    public static void testDivision() {

        try {

            click("8");
            click("÷");
            click("2");
            click("=");

            printResult("TC18 Division");

        } catch (Exception e) {

            System.out.println("TC18 Failed");

        }

        clearScreen();
    }

    public static void testDecimalOperation() {

        try {

            click("2");
            click(".");
            click("5");

            click("+");

            click("1");
            click(".");
            click("5");

            click("=");

            printResult("TC19 Decimal Operation");

        } catch (Exception e) {

            System.out.println("TC19 Failed");

        }

        clearScreen();
    }

    public static void testNegativeResult() {

        try {

            click("5");
            click("−");
            click("8");
            click("=");

            printResult("TC20 Negative Result");

        } catch (Exception e) {

            System.out.println("TC20 Failed");

        }

        clearScreen();
    }

    public static void testDivideByZero() {

        try {

            click("5");
            click("÷");
            click("0");
            click("=");

            printResult("TC21 Divide by Zero");

        } catch (Exception e) {

            System.out.println("TC21 Failed");

        }

        clearScreen();
    }

    // =============================
    public static void clearScreen() {

        try {

            driver.findElement(
                    By.xpath("//span[normalize-space()='AC']")).click();

            System.out.println("TC22 Screen Cleared");

        } catch (Exception e) {

            System.out.println("Clear Failed");

        }
    }

    public static void rapidClickTest() {

        try {

            for (int i = 0; i < 10; i++)
                click("9");

            System.out.println("TC27 Rapid Click Handled");

        } catch (Exception e) {

            System.out.println("TC27 Failed");

        }

        clearScreen();
    }

    // =============================
    // HELPER METHODS

    public static void click(String value) {

        driver.findElement(
                By.xpath("//span[normalize-space()='" + value + "']"))
                .click();
    }

    public static void printResult(String testName) {

        String result =
                driver.findElement(By.id("sciOutPut")).getText();

        System.out.println(testName + " Result: " + result);
    }

    public static void closeBrowser() {

        driver.quit();

        System.out.println("Browser Closed");
    }

}