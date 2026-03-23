//package PageObjects;
//
//import java.time.Duration;
//import java.util.Set;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class FlipkartTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//    static JavascriptExecutor js;
//
//    public static void main(String[] args) {
//
//        setupDriver();
//        openFlipkart();
//        closeLoginPopup();
//        searchProduct("moto");
//        clickFirstProduct();
//        addToCart();
//        
//        System.out.println("TEST COMPLETED SUCCESSFULLY");
//        // driver.quit();
//    }
//
//    // ================= DRIVER SETUP =================
//
//    public static void setupDriver() {
//
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
//        options.addArguments("--disable-notifications");
//
//        driver = new ChromeDriver(options);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        js = (JavascriptExecutor) driver;
//
//        System.out.println("Browser launched");
//    }
//
//    // ================= OPEN WEBSITE =================
//
//    public static void openFlipkart() {
//
//        driver.get("https://www.flipkart.com/");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
//
//        System.out.println("Flipkart loaded");
//    }
//
//    // ================= CLOSE LOGIN POPUP =================
//
//    public static void closeLoginPopup() {
//
//        try {
//            WebElement closeBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//button[contains(text(),'✕')]")));
//
//            closeBtn.click();
//            System.out.println("Login popup closed");
//
//        } catch (Exception e) {
//            System.out.println("Login popup not displayed");
//        }
//    }
//
//    // ================= SEARCH PRODUCT =================
//
//    public static void searchProduct(String productName) {
//
//        WebElement searchBox = wait.until(
//                ExpectedConditions.elementToBeClickable(By.name("q")));
//
//        searchBox.clear();
//        searchBox.sendKeys(productName);
//        searchBox.sendKeys(Keys.ENTER);
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(
//                By.xpath("//div[contains(@data-id,'')]")));
//
//        System.out.println("Search results loaded");
//    }
//
//    // ================= CLICK FIRST PRODUCT =================
//
//    public static void clickFirstProduct() {
//
//        String parentWindow = driver.getWindowHandle();
//
//        WebElement firstProduct = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("(//a[contains(@href,'/p/')])[1]")));
//
//        js.executeScript("arguments[0].scrollIntoView(true);", firstProduct);
//        js.executeScript("arguments[0].click();", firstProduct);
//
//        // Switch window
//        Set<String> windows = driver.getWindowHandles();
//
//        for (String win : windows) {
//            if (!win.equals(parentWindow)) {
//                driver.switchTo().window(win);
//                break;
//            }
//        }
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//span[contains(@class,'B_NuCI')]")));
//
//        System.out.println("Product page opened");
//    }
//
//    // ================= ADD TO CART =================
//
//    public static void addToCart() {
//
//        try {
//
//            WebElement addToCart = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//button[contains(text(),'Add to cart')]")));
//
//            js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
//            addToCart.click();
//
//            System.out.println("Product added to cart successfully");
//
//        } catch (Exception e) {
//            System.out.println("Add to Cart button not available");
//        }
//    }
//}







package PageObjects;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FlipkartTest {

    static WebDriver driver;  
    static WebDriverWait wait;

    public static void main(String[] args) {

        driver = new ChromeDriver();   
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15)); 
        driver.get("https://www.flipkart.com/");

        closeLoginPopup();
        searchProduct("moto");
        selectProductByText("G96");

        switchToNewWindow();

        if (validateProductPage("motorola-g96")) {
            clickBuyNow();
        }
        
//        handleLogin();

  

        System.out.println("Execution completed");
    }

    public static void closeLoginPopup() {

        try {
           

            
            
           
            
            
            WebElement closeBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//span[@role='button']")));

            closeBtn.click();
            System.out.println("Login popup closed successfully");

        } catch (Exception e) {
            System.out.println("Login popup not displayed");
        }
    }
    
    
    
    
    public static void searchProduct(String productName) {

        try {

            WebElement searchBox = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("q")));

            searchBox.clear();
            searchBox.sendKeys(productName);
            searchBox.sendKeys(Keys.ENTER);

            // Wait for results
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//div[@data-id]")));

            System.out.println("Search results loaded for: " + productName);

            // Validate results count
            List<WebElement> products = driver.findElements(By.xpath("//div[@data-id]"));
            System.out.println("Total products found: " + products.size());

            if (products.size() > 0) {
                System.out.println("Search Test PASSED");
            } else {
                System.out.println("Search Test FAILED");
            }

        } catch (Exception e) {
            System.out.println("Search failed");
        }
    }
    
    
    
    
    public static void selectProductByText(String expectedText) {

        try {

            // Wait until products load
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//a[contains(@class,'pIpigb')]")));

            // Get all product titles
            List<WebElement> products = driver.findElements(
                    By.xpath("//a[contains(@class,'pIpigb')]"));

            System.out.println("Total products found: " + products.size());

            boolean productFound = false;

            for (WebElement product : products) {

                String productName = product.getText();
                System.out.println("Checking: " + productName);

                if (productName.toLowerCase().contains(expectedText.toLowerCase())) {

                    System.out.println("Matched Product Found: " + productName);

                    product.click();
                    productFound = true;
                    break;
                }
            }

            if (!productFound) {
                System.out.println("No matching product found");
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Product selection failed");
        }
    }
    
    
    public static void switchToNewWindow() {

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            driver.switchTo().window(window);
        }

        System.out.println("Switched to product window");
    }
    
    
    public static boolean validateProductPage(String expectedText) {

        wait.until(ExpectedConditions.urlContains(expectedText));

        String currentURL = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentURL);

        return currentURL.toLowerCase().contains(expectedText.toLowerCase());
    }
    
    public static void clickBuyNow() {

        try {

            WebElement buyNowBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[text()='Buy now']")));

            buyNowBtn.click();

            System.out.println("Buy Now button clicked successfully");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Buy Now button not available");
        }
    }


    
    
    
    
    public static void handleLogin() {

        try {

            // Wait for mobile input field
            WebElement mobileField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[@type='text']")));

            mobileField.clear();
            mobileField.sendKeys("9490944675");

            System.out.println("Mobile number entered");

            // Click Continue button
            WebElement continueBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(text(),'Continue')]")));

            continueBtn.click();	

            System.out.println("Continue button clicked");

            // Wait for OTP field to appear
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@type='text']")));

            System.out.println("Waiting for manual OTP entry...");

            // Pause for manual OTP
            Thread.sleep(30000);  // 30 seconds to enter OTP manually

            System.out.println("OTP entry time completed");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Login handling failed");
        }
    }

    
    
    
}







//
//
//package PageObjects;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class FlipkartTest {
//
//    static WebDriver driver;
//
//    public static void main(String[] args) {
//
//        launchBrowser();          // F_01
//        openFlipkart();           // F_02
//        verifyPageTitle();        // F_03
//        verifyHTTPS();            // F_04
//
//        verifyLogo();             // F_06
//        verifySearchBar();        // F_07
//        verifyCartIcon();         // F_08
//        verifyLoginButton();      // F_09
//        verifyCategories();       // F_10
//        closeLoginPopup();
//
//        searchUsingEnter("Mobile");       // F_17
//        searchUsingIcon("Laptop");        // F_18
//        verifyAutoSuggestion("Sam");      // F_19
//        verifyEmptySearch();              // F_20
//        verifyPagination();               // F_21
//        sortLowToHigh();                  // F_22
//        sortHighToLow();                  // F_23
//
//
//        closeBrowser();           // F_05
//
//        System.out.println("Execution Completed");
//    }
//
//    // ==============================
//    // F_01 - Launch Chrome
//    // ==============================
//    public static void launchBrowser() {
//        try {
//            driver = new ChromeDriver();
//            driver.manage().window().maximize();
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//            // ✅ Initialize wait here
//            wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//            System.out.println("F_01 PASSED: Chrome launched");
//        } catch (Exception e) {
//            System.out.println("F_01 FAILED");
//        }
//    }
//
//
//    // ==============================
//    // F_02 - Open Flipkart
//    // ==============================
//    public static void openFlipkart() {
//        driver.get("https://www.flipkart.com/");
//        System.out.println("F_02 PASSED: Flipkart opened");
//    }
//
//    // ==============================
//    // F_03 - Verify Title
//    // ==============================
//    public static void verifyPageTitle() {
//        String title = driver.getTitle();
//        System.out.println("Page Title: " + title);
//
//        if (title.toLowerCase().contains("online shopping")) {
//            System.out.println("F_03 PASSED");
//        } else {
//            System.out.println("F_03 FAILED");
//        }
//    }
//
//    // ==============================
//    // F_04 - Verify HTTPS
//    // ==============================
//    public static void verifyHTTPS() {
//        if (driver.getCurrentUrl().startsWith("https://")) {
//            System.out.println("F_04 PASSED: Secure site");
//        } else {
//            System.out.println("F_04 FAILED");
//        }
//    }
//
//    // ==============================
//    // F_06 - Verify Logo
//    // ==============================
//    public static void verifyLogo() {
//        try {
//            WebElement logo = driver.findElement(By.xpath("//img[@title='Flipkart']"));
//
//            if (logo.isDisplayed()) {
//                System.out.println("F_06 PASSED: Logo visible");
//            } else {
//                System.out.println("F_06 FAILED: Logo not visible");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_06 FAILED: Logo not found");
//        }
//    }
//
//    // ==============================
//    // F_07 - Verify Search Bar
//    // ==============================
//    public static void verifySearchBar() {
//        try {
//            WebElement searchBar = driver.findElement(By.name("q"));
//
//            if (searchBar.isDisplayed()) {
//                System.out.println("F_07 PASSED: Search bar visible");
//            } else {
//                System.out.println("F_07 FAILED");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_07 FAILED: Search bar not found");
//        }
//    }
//
//    // ==============================
//    // F_08 - Verify Cart Icon
//    // ==============================
//    public static void verifyCartIcon() {
//        try {
//            WebElement cart = driver.findElement(By.xpath("//a[contains(@href,'/viewcart')]"));
//
//            if (cart.isDisplayed()) {
//                System.out.println("F_08 PASSED: Cart icon visible");
//            } else {
//                System.out.println("F_08 FAILED");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_08 FAILED: Cart icon not found");
//        }
//    }
//
//    // ==============================
//    // F_09 - Verify Login Button
//    // ==============================
//    public static void verifyLoginButton() {
//        try {
//            WebElement login = driver.findElement(By.xpath("//a[contains(@href,'account')]"));
//
//            if (login.isDisplayed()) {
//                System.out.println("F_09 PASSED: Login button visible");
//            } else {
//                System.out.println("F_09 FAILED");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_09 FAILED: Login button not found");
//        }
//    }
//
//    // ==============================
//    // F_10 - Verify Categories
//    // ==============================
//    public static void verifyCategories() {
//        try {
//            List<WebElement> categories = driver.findElements(
//                    By.xpath("//div[contains(@class,'_37M3Pb')]//a"));
//
//            if (categories.size() > 0) {
//                System.out.println("F_10 PASSED: Categories visible (" + categories.size() + " found)");
//            } else {
//                System.out.println("F_10 FAILED: No categories found");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_10 FAILED: Categories not found");
//        }
//    }
//    
//    
//    
//    public static void closeLoginPopup() {
//
//        try {
//           
//
//            
//            
//           
//            
//            
//            WebElement closeBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//span[@role='button']")));
//
//            closeBtn.click();
//            System.out.println("Login popup closed successfully");
//
//        } catch (Exception e) {
//            System.out.println("Login popup not displayed");
//        }
//    }
//    
//    
//    
//    
//    public static void searchUsingEnter(String product) {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.name("q")));
//
//            searchBox.clear();
//            searchBox.sendKeys(product);
//            searchBox.sendKeys(Keys.ENTER);
//
//            wait.until(ExpectedConditions.presenceOfElementLocated(
//                    By.xpath("//div[@data-id]")));
//
//            System.out.println("F_17 PASSED: Search results displayed for " + product);
//
//        } catch (Exception e) {
//            System.out.println("F_17 FAILED");
//        }
//    }
//
//    
//    
//    public static void searchUsingIcon(String product) {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.name("q")));
//
//            searchBox.clear();
//            searchBox.sendKeys(product);
//
//            WebElement searchIcon = driver.findElement(
//                    By.xpath("//button[@type='submit']"));
//
//            searchIcon.click();
//
//            wait.until(ExpectedConditions.presenceOfElementLocated(
//                    By.xpath("//div[@data-id]")));
//
//            System.out.println("F_18 PASSED: Search using icon successful");
//
//        } catch (Exception e) {
//            System.out.println("F_18 FAILED");
//        }
//    }
//
//    
//    
//    public static void verifyAutoSuggestion(String text) {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.name("q")));
//
//            searchBox.clear();
//            searchBox.sendKeys(text);
//
//            wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.xpath("//li[contains(@class,'_3D0G9a')]")));
//
//            List<WebElement> suggestions = driver.findElements(
//                    By.xpath("//li[contains(@class,'_3D0G9a')]"));
//
//            if (suggestions.size() > 0) {
//                System.out.println("F_19 PASSED: Auto suggestions displayed");
//            } else {
//                System.out.println("F_19 FAILED");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_19 FAILED");
//        }
//    }
//
//    
//    public static void verifyEmptySearch() {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.name("q")));
//
//            searchBox.clear();
//
//            WebElement searchIcon = driver.findElement(
//                    By.xpath("//button[@type='submit']"));
//
//            searchIcon.click();
//
//            // Flipkart normally reloads page or does nothing
//            String currentUrl = driver.getCurrentUrl();
//
//            if (currentUrl.contains("flipkart")) {
//                System.out.println("F_20 PASSED: Empty search handled properly");
//            } else {
//                System.out.println("F_20 FAILED");
//            }
//
//        } catch (Exception e) {
//            System.out.println("F_20 FAILED");
//        }
//    }
//
//    
//    public static void verifyPagination() {
//
//        try {
//            wait.until(ExpectedConditions.presenceOfElementLocated(
//                    By.xpath("//a[contains(text(),'2')]")));
//
//            WebElement page2 = driver.findElement(
//                    By.xpath("//a[contains(text(),'2')]"));
//
//            page2.click();
//
//            wait.until(ExpectedConditions.urlContains("page=2"));
//
//            System.out.println("F_21 PASSED: Page 2 loaded");
//
//        } catch (Exception e) {
//            System.out.println("F_21 FAILED");
//        }
//    }
//
//    
//    public static void sortLowToHigh() {
//
//        try {
//            WebElement lowToHigh = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[contains(text(),'Price -- Low to High')]")));
//
//            lowToHigh.click();
//
//            System.out.println("F_22 PASSED: Sorted Low to High");
//
//        } catch (Exception e) {
//            System.out.println("F_22 FAILED");
//        }
//    }
//
//    
//    public static void sortHighToLow() {
//
//        try {
//            WebElement highToLow = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[contains(text(),'Price -- High to Low')]")));
//
//            highToLow.click();
//
//            System.out.println("F_23 PASSED: Sorted High to Low");
//
//        } catch (Exception e) {
//            System.out.println("F_23 FAILED");
//        }
//    }
//
//    
//    
//    
//    
//    
//    
//    
//    
//
//    // ==============================
//    // F_05 - Close Browser
//    // ==============================
//    public static void closeBrowser() {
//        driver.quit();
//        System.out.println("F_05 PASSED: Browser closed");
//    }
//}




//
//
//
//package PageObjects;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.*;
//
//public class FlipkartTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//
//    public static void main(String[] args) {
//
//        launchBrowser();
//        openFlipkart();
//        closeLoginPopup();
//
//        // Basic validations
//        verifyPageTitle();
//        verifyHTTPS();
//        verifyLogo();
//        verifySearchBar();
//        verifyCartIcon();
//        verifyLoginButton();
//        verifyCategories();
//
//        // Search & Filter
//        searchUsingEnter("Mobile");
//        sortLowToHigh();
//        sortHighToLow();
//        applyBrandFilter("Samsung");
//        applyRatingFilter();
//
//        // Product Flow
//        openFirstProduct();
//        switchToProductWindow();
//        verifyProductTitle();
//        verifyProductPrice();
//        verifyRating();
//        verifyImages();
//        zoomImage();
//        enterPincode("500081");
//
//        addToCart();
//        openCart();
//        verifyCartItem();
//        updateQuantity();
//        removeItem();
//
//        closeBrowser();
//
//        System.out.println("Execution Completed Successfully");
//    }
//
//    // ==============================
//    public static void launchBrowser() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        System.out.println("Browser Launched");
//    }
//
//    public static void openFlipkart() {
//        driver.get("https://www.flipkart.com/");
//    }
//
//    public static void closeLoginPopup() {
//        try {
//            WebElement close = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//span[text()='✕']")));
//            close.click();
//        } catch (Exception e) {
//            System.out.println("Popup not displayed");
//        }
//    }
//
//    // ==============================
//    // SEARCH
//    public static void searchUsingEnter(String product) {
//        WebElement search = wait.until(
//                ExpectedConditions.elementToBeClickable(By.name("q")));
//        search.clear();
//        search.sendKeys(product);
//        search.sendKeys(Keys.ENTER);
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(
//                By.xpath("//div[@data-id]")));
//        System.out.println("Search Completed");
//    }
//
//    public static void sortLowToHigh() {
//        try {
//            WebElement sort = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[contains(text(),'Price -- Low to High')]")));
//            sort.click();
//        } catch (Exception e) {}
//    }
//
//    public static void sortHighToLow() {
//        try {
//            WebElement sort = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[contains(text(),'Price -- High to Low')]")));
//            sort.click();
//        } catch (Exception e) {}
//    }
//
//    // ==============================
//    // FILTERS
//    public static void applyBrandFilter(String brand) {
//        try {
//            WebElement filter = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[text()='" + brand + "']/preceding-sibling::div")));
//            filter.click();
//        } catch (Exception e) {}
//    }
//
//    public static void applyRatingFilter() {
//        try {
//            WebElement rating = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[contains(text(),'4★ & above')]")));
//            rating.click();
//        } catch (Exception e) {}
//    }
//
//    // ==============================
//    // PRODUCT
//    public static void openFirstProduct() {
//        WebElement product = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("(//a[contains(@class,'pIpigb')])[1]")));
//        product.click();
//    }
//
//    public static void switchToProductWindow() {
//        Set<String> windows = driver.getWindowHandles();
//        for (String window : windows) {
//            driver.switchTo().window(window);
//        }
//    }
//
//    public static void verifyProductTitle() {
//        WebElement title = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//span[contains(@class,'VU-ZEz')]")));
//        System.out.println("Title: " + title.getText());
//    }
//
//    public static void verifyProductPrice() {
//        WebElement price = driver.findElement(
//                By.xpath("//div[contains(@class,'Nx9bqj')]"));
//        System.out.println("Price: " + price.getText());
//    }
//
//    public static void verifyRating() {
//        try {
//            WebElement rating = driver.findElement(
//                    By.xpath("//div[contains(@class,'XQDdHH')]"));
//            System.out.println("Rating: " + rating.getText());
//        } catch (Exception e) {}
//    }
//
//    public static void verifyImages() {
//        List<WebElement> images = driver.findElements(
//                By.xpath("//img[contains(@class,'_0DkuPH')]"));
//        System.out.println("Images Found: " + images.size());
//    }
//
//    public static void zoomImage() {
//        try {
//            WebElement img = driver.findElement(
//                    By.xpath("//img[contains(@class,'_0DkuPH')]"));
//            Actions act = new Actions(driver);
//            act.moveToElement(img).perform();
//        } catch (Exception e) {}
//    }
//
//    public static void enterPincode(String pin) {
//        try {
//            WebElement pincode = driver.findElement(
//                    By.xpath("//input[@placeholder='Enter pincode']"));
//            pincode.sendKeys(pin);
//            pincode.sendKeys(Keys.ENTER);
//        } catch (Exception e) {}
//    }
//
//    public static void addToCart() {
//        WebElement add = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//button[contains(text(),'Add to cart')]")));
//        add.click();
//        System.out.println("Added to Cart");
//    }
//
//    // ==============================
//    // CART
//    public static void openCart() {
//        WebElement cart = driver.findElement(
//                By.xpath("//a[contains(@href,'viewcart')]"));
//        cart.click();
//    }
//
//    public static void verifyCartItem() {
//        List<WebElement> items = driver.findElements(
//                By.xpath("//div[contains(@class,'_2-uG6-')]"));
//        System.out.println("Cart Items: " + items.size());
//    }
//
//    public static void updateQuantity() {
//        try {
//            WebElement plus = driver.findElement(
//                    By.xpath("//button[contains(text(),'+')]"));
//            plus.click();
//        } catch (Exception e) {}
//    }
//
//    public static void removeItem() {
//        try {
//            WebElement remove = driver.findElement(
//                    By.xpath("//div[text()='Remove']"));
//            remove.click();
//        } catch (Exception e) {}
//    }
//
//    // ==============================
//    public static void verifyPageTitle() {
//        if (driver.getTitle().toLowerCase().contains("online shopping"))
//            System.out.println("Title Verified");
//    }
//
//    public static void verifyHTTPS() {
//        if (driver.getCurrentUrl().startsWith("https"))
//            System.out.println("HTTPS Verified");
//    }
//
//    public static void verifyLogo() {
//        driver.findElement(By.xpath("//img[@title='Flipkart']")).isDisplayed();
//    }
//
//    public static void verifySearchBar() {
//        driver.findElement(By.name("q")).isDisplayed();
//    }
//
//    public static void verifyCartIcon() {
//        driver.findElement(By.xpath("//a[contains(@href,'viewcart')]")).isDisplayed();
//    }
//
//    public static void verifyLoginButton() {
//        driver.findElement(By.xpath("//a[contains(@href,'account')]")).isDisplayed();
//    }
//
//    public static void verifyCategories() {
//        List<WebElement> cats = driver.findElements(
//                By.xpath("//div[contains(@class,'_37M3Pb')]//a"));
//        System.out.println("Categories: " + cats.size());
//    }
//
//    public static void closeBrowser() {
//        driver.quit();
//    }
//}
//
//
//
//
//



















