package PageObjects;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.time.Duration;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest {

    public static void main(String[] args) throws Exception {

        // ================= EXCEL SETUP =================
        String excelPath = System.getProperty("user.dir")
                + "/src/test/resources/TestData.xlsx";

        FileInputStream fis = new FileInputStream(new File(excelPath));
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);
        DataFormatter formatter = new DataFormatter();

        // ================= SELENIUM SETUP =================
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ================= DATA DRIVEN LOOP =================
        for (int i = 1; i <= sheet.getLastRowNum(); i++) {

            Row row = sheet.getRow(i);
            if (row == null) {
                continue;
            }

            String username = formatter.formatCellValue(row.getCell(0));
            String password = formatter.formatCellValue(row.getCell(1));

            driver.get("https://the-internet.herokuapp.com/login");

            // ================= LOCATE ELEMENTS =================
            WebElement userField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("username")));
            WebElement passField = driver.findElement(By.id("password"));
            WebElement loginBtn = driver.findElement(By.cssSelector("button[type='submit']"));

            // ================= VISIBLE TYPING =================
            userField.clear();
            for (char c : username.toCharArray()) {
                userField.sendKeys(String.valueOf(c));
                Thread.sleep(200); // slow typing
            }

            passField.clear();
            for (char c : password.toCharArray()) {
                passField.sendKeys(String.valueOf(c));
                Thread.sleep(200); // slow typing
            }

            Thread.sleep(1500); // pause before login click
            loginBtn.click();

            // ================= VALIDATION =================
            String status;
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".flash.success")));
                status = "PASS";
            } catch (Exception e) {
                status = "FAIL";
            }

            // ================= WRITE RESULT =================
            row.createCell(2).setCellValue(status);
            System.out.println("Username: " + username + " | Result: " + status);

            Thread.sleep(2000); // pause between test cases
        }

        // ================= SAVE EXCEL =================
        fis.close();
        FileOutputStream fos = new FileOutputStream(excelPath);
        workbook.write(fos);

        workbook.close();
        fos.close();

        driver.quit();
        System.out.println("=== TEST EXECUTION COMPLETED ===");
    }
}
