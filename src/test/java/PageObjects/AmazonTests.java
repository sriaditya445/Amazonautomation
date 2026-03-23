package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.Set;

public class AmazonTests {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Launching Browser...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Opening Amazon...");
        driver.get("https://www.amazon.in");

        // Hover on Account & Lists
        WebElement accountList = driver.findElement(By.id("nav-link-accountList"));
        Actions action = new Actions(driver);

        System.out.println("Hovering on Account & Lists...");
        action.moveToElement(accountList).perform();

        Thread.sleep(2000);

        System.out.println("Clicking Sign In...");
        driver.findElement(By.xpath("//span[text()='Sign in']")).click();

        System.out.println("Entering Mobile Number...");
        driver.findElement(By.id("ap_email")).sendKeys("9490944675");

        driver.findElement(By.id("continue")).click();

        System.out.println("Entering Password...");
        driver.findElement(By.id("ap_password")).sendKeys("your_password");

        driver.findElement(By.id("signInSubmit")).click();

        System.out.println("Login Completed Successfully.");

        Thread.sleep(3000);

        // Search Product
        System.out.println("Searching Product...");
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Samsung Mobile");
        driver.findElement(By.id("nav-search-submit-button")).click();

        System.out.println("Product Search Completed.");

        Thread.sleep(3000);

        // Click First Product
        System.out.println("Opening First Product...");
        driver.findElement(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result'] h2 a")).click();

        // Switch to new tab
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
        }

        System.out.println("Product Page Opened.");

        Thread.sleep(3000);

        // Select Quantity
        System.out.println("Selecting Quantity...");
        Select quantity = new Select(driver.findElement(By.id("quantity")));
        quantity.selectByVisibleText("2");

        // Add to Cart
        System.out.println("Adding Product to Cart...");
        driver.findElement(By.id("add-to-cart-button")).click();

        System.out.println("Product Added to Cart Successfully.");

        Thread.sleep(4000);

        // Open Cart
        System.out.println("Opening Cart...");
        driver.findElement(By.id("nav-cart")).click();

        System.out.println("Cart Page Opened Successfully.");

        Thread.sleep(3000);

        // Go back to product page
        driver.navigate().back();

        Thread.sleep(2000);

        // Add to Wishlist (if visible)
        try {
            System.out.println("Adding Product to Wishlist...");
            driver.findElement(By.id("add-to-wishlist-button-submit")).click();
            System.out.println("Product Added to Wishlist.");
        } catch (Exception e) {
            System.out.println("Wishlist button not available.");
        }

        Thread.sleep(3000);

        // Logout
        System.out.println("Logging Out...");
        WebElement accountHover = driver.findElement(By.id("nav-link-accountList"));
        action.moveToElement(accountHover).perform();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='Sign Out']")).click();

        System.out.println("Logout Successful.");

        Thread.sleep(3000);

        driver.quit();
        System.out.println("Browser Closed Successfully.");
    }
}
