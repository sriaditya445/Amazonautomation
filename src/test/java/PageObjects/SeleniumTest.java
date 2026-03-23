

//login and menu clicking



//package PageObjects;
//
//import java.time.Duration;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SeleniumTest {
//
//    public static void main(String[] args) throws Exception {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://www.amazon.in/");
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        Actions actions = new Actions(driver);
//
//        // ================= HOME LOAD =================
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//        // ================= LOGIN =================
//        actions.moveToElement(
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.id("nav-link-accountList")))).perform();
//
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//a[contains(@href,'signin')]"))).click();
//
//        WebElement mobile = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("ap_email_login")));
//        mobile.sendKeys("9490944675");
//
//        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue"))).click();
//
//        WebElement otpBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//span[@id='auth-login-via-otp-btn']//input")));
//        js.executeScript("arguments[0].click();", otpBtn);
//
//        System.out.println(" Enter OTP manually...");
//        Thread.sleep(20000); // manual OTP
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//        System.out.println(" Login successful");
//
//        // =====================================================
//        // ========== CAPTURE TOP NAV MENU TEXTS ================
//        // =====================================================
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-xshop")));
//
//        List<WebElement> navLinks = driver.findElements(
//                By.cssSelector("#nav-xshop a.nav-a"));
//
//        List<String> menuNames = new ArrayList<>();
//
//        for (WebElement el : navLinks) {
//            String name = el.getText().trim();
//            if (!name.isEmpty() && !name.equalsIgnoreCase("MX Player")) {
//                menuNames.add(name);
//            }
//        }
//
//        System.out.println("\nMenus captured: " + menuNames.size());
//        menuNames.forEach(m -> System.out.println(" - " + m));
//
//        // =====================================================
//        // ========== CLICK EACH TOP NAV MENU ===================
//        // =====================================================
//
//        for (String menu : menuNames) {
//
//            try {
//                System.out.println("\n➡ Clicking menu: " + menu);
//
//                WebElement menuEl = wait.until(
//                        ExpectedConditions.elementToBeClickable(
//                                By.xpath("//div[@id='nav-xshop']//a[normalize-space()='" + menu + "']")));
//
//                js.executeScript("arguments[0].scrollIntoView(true);", menuEl);
//                js.executeScript("arguments[0].click();", menuEl);
//
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.id("nav-logo-sprites")));
//
//                System.out.println(" Opened: " + driver.getTitle());
//
//                driver.navigate().back();
//
//                wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-xshop")));
//
//            } catch (Exception e) {
//                System.out.println("⚠ Skipped menu: " + menu);
//            }
//        }
//
//        System.out.println("\n ALL TOP NAV MENUS CLICKED SUCCESSFULLY");
//
//        // driver.quit();
//    }
//}






//login/clicking/add2cart not working

//package PageObjects;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SeleniumTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//    static JavascriptExecutor js;
//    static Actions actions;
//
//    public static void main(String[] args) throws InterruptedException {
//
//        // ===== DRIVER SETUP =====
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--window-size=1200,800");
//
//        driver = new ChromeDriver(options);
//        driver.manage().window().maximize();
//
//        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        js = (JavascriptExecutor) driver;
//        actions = new Actions(driver);
//
//        // ===== OPEN AMAZON =====
//        driver.get("https://www.amazon.in/");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//        // ===== LOGIN =====
//        login();
//
//        // ===== CLICK TOP NAV MENUS =====
//        clickAllNavMenus();
//
//        // ===== SEARCH & ADD TO CART =====
//        searchAndAddToCart("moto");
//
//        System.out.println("\nFlow executed successfully");
//
//        // driver.quit();
//    }
//
//    // ===== LOGIN FLOW =====
//    private static void login() {
//
//        WebElement accountList = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//
//        actions.moveToElement(accountList).perform();
//
//        WebElement signInBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@id='nav-flyout-accountList']//a[contains(@href,'signin')]")));
//
//        signInBtn.click();
//
//        WebElement mobileInput = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("ap_email_login")));
//
//        mobileInput.sendKeys("9490944675");   // demo number
//        driver.findElement(By.id("continue")).click();
//
//        WebElement otpBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//span[@id='auth-login-via-otp-btn']//input")));
//
//        js.executeScript("arguments[0].click();", otpBtn);
//
//        System.out.println("OTP requested (manual verification)");
//    }
//
//    // ===== CLICK ALL TOP NAV MENUS =====
//    private static void clickAllNavMenus() throws InterruptedException {
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-xshop")));
//
//        List<WebElement> menus = driver.findElements(
//                By.xpath("//div[@id='nav-xshop']//a[contains(@class,'nav-a') and normalize-space()]"));
//
//        for (int i = 0; i < menus.size(); i++) {
//            try {
//                menus = driver.findElements(
//                        By.xpath("//div[@id='nav-xshop']//a[contains(@class,'nav-a') and normalize-space()]"));
//
//                WebElement menu = menus.get(i);
//                String name = menu.getText().trim();
//
//                if (name.isEmpty() || name.equalsIgnoreCase("MX Player")) continue;
//
//                wait.until(ExpectedConditions.elementToBeClickable(menu)).click();
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//                driver.navigate().back();
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//            } catch (Exception e) {
//                System.out.println("Skipped menu");
//            }
//        }
//    }
//
//    // ===== SEARCH PRODUCT & ADD TO CART =====
//    private static void searchAndAddToCart(String keyword) throws InterruptedException {
//
//        WebElement searchBox = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
//
//        searchBox.clear();
//        searchBox.sendKeys(keyword);
//        searchBox.sendKeys(Keys.ENTER);
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(
//                By.xpath("//div[@data-component-type='s-search-result']")));
//
//        List<WebElement> products = wait.until(
//                ExpectedConditions.presenceOfAllElementsLocatedBy(
//                        By.xpath("//div[@data-component-type='s-search-result']//h2//a")));
//
//        WebElement productToClick = null;
//
//        for (WebElement product : products) {
//            if (!product.getText().trim().isEmpty()) {
//                productToClick = product;
//                break;
//            }
//        }
//
//        if (productToClick == null) {
//            throw new RuntimeException("No product found");
//        }
//
//        String parentWindow = driver.getWindowHandle();
//
//        js.executeScript("arguments[0].scrollIntoView({block:'center'});", productToClick);
//
//        try {
//            productToClick.click();
//        } catch (Exception e) {
//            js.executeScript("arguments[0].click();", productToClick);
//        }
//
//        Set<String> windows = driver.getWindowHandles();
//        for (String window : windows) {
//            if (!window.equals(parentWindow)) {
//                driver.switchTo().window(window);
//                break;
//            }
//        }
//
//        WebElement addToCartBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
//
//        js.executeScript("arguments[0].scrollIntoView({block:'center'});", addToCartBtn);
//        js.executeScript("arguments[0].click();", addToCartBtn);
//
//        System.out.println("Product added to cart successfully");
//    }
//}








//
//add to cart not working
//
//package PageObjects;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Scanner;
//import java.util.Set;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SeleniumTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//    static JavascriptExecutor js;
//    static Actions actions;
//    static Scanner scanner = new Scanner(System.in);
//
//    public static void main(String[] args) throws Exception {
//
//        setupDriver();
//        openAmazon();
//
//        // Step 1: Login
//        testLogin();
//
//        // Step 2: Click all menus with zoom
//        clickAllMenusWithZoom();
//
//        // Step 3: Search & Cart
//        testSearchAndAddToCart("moto");
//
//        System.out.println("\nALL TEST CASES COMPLETED SUCCESSFULLY");
//    }
//
//    // ================= SETUP =================
//    private static void setupDriver() {
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
//        options.addArguments("--disable-notifications");
//
//        driver = new ChromeDriver(options);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        js = (JavascriptExecutor) driver;
//        actions = new Actions(driver);
//
//        System.out.println("Driver initialized");
//    }
//
//    private static void openAmazon() {
//        driver.get("https://www.amazon.in/");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//        System.out.println("Amazon homepage loaded");
//    }
//
//    // ================= LOGIN =================
//    private static void testLogin() throws Exception {
//
//        WebElement accountList = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//
//        actions.moveToElement(accountList).perform();
//
//        WebElement signInBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@id='nav-flyout-accountList']//a[contains(@href,'signin')]")));
//
//        signInBtn.click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));
//
//        System.out.print("Enter mobile number: ");
//        String mobile = scanner.nextLine();
//
//        driver.findElement(By.id("ap_email_login")).sendKeys(mobile);
//        driver.findElement(By.id("continue")).click();
//
//        System.out.println("Enter OTP manually and press ENTER here...");
//        scanner.nextLine();
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//        System.out.println("Login successful");
//    }
//
//    // ================= MENU CLICKING =================
//    private static void clickAllMenusWithZoom() throws Exception {
//
//        System.out.println("\nCLICKING ALL MENUS");
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-xshop")));
//
//        List<WebElement> menus = driver.findElements(
//                By.xpath("//div[@id='nav-xshop']//a[contains(@class,'nav-a')]"));
//
//        for (int i = 0; i < menus.size(); i++) {
//
//            // Re-fetch fresh menu list
//            menus = driver.findElements(
//                    By.xpath("//div[@id='nav-xshop']//a[contains(@class,'nav-a')]"));
//
//            WebElement menu = menus.get(i);
//            String name = menu.getText().trim();
//
//            if (name.isEmpty() || name.equalsIgnoreCase("MX Player")) {
//                continue;
//            }
//
//            // Scroll menu into view
//            js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'center'});", menu);
//            Thread.sleep(500);
//
//            // Apply zoom only for menu click
//            applyZoom();
//
//            System.out.println("Clicking menu: " + name);
//
//            wait.until(ExpectedConditions.elementToBeClickable(menu)).click();
//
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//            Thread.sleep(1500);
//
//            // Go back
//            driver.navigate().back();
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-xshop")));
//
//            Thread.sleep(1000);
//        }
//
//        // Remove zoom after all menus
//        removeZoom();
//
//        System.out.println("\nALL MENUS CLICKED SUCCESSFULLY");
//    }
//
//    // ================= SEARCH & CART =================
//    private static void testSearchAndAddToCart(String keyword) throws Exception {
//
//        WebElement searchBox = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
//
//        searchBox.sendKeys(keyword);
//        searchBox.sendKeys(Keys.ENTER);
//
//        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-logo-sprites")));
//        Thread.sleep(2000);
//
//        List<WebElement> products = driver.findElements(
//                By.xpath("//div[@data-component-type='s-search-result']//h2//span"));
//
//        WebElement firstProduct = products.get(0).findElement(By.xpath("./ancestor::a"));
//
//        String parentWindow = driver.getWindowHandle();
//        firstProduct.click();
//
//        Set<String> windows = driver.getWindowHandles();
//        for (String w : windows) {
//            if (!w.equals(parentWindow)) {
//                driver.switchTo().window(w);
//            }
//        }
//
//        WebElement addToCartBtn = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
//        addToCartBtn.click();
//
//        Thread.sleep(3000);
//
//        WebElement cartIcon = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("nav-cart")));
//        cartIcon.click();
//
//        wait.until(ExpectedConditions.urlContains("cart"));
//
//        System.out.println("Product added and cart opened");
//    }
//
//    // ================= ZOOM =================
//    private static void applyZoom() throws Exception {
//        js.executeScript("document.body.style.zoom='33%'");
//        Thread.sleep(600);
//    }
//
//    private static void removeZoom() throws Exception {
//        js.executeScript("document.body.style.zoom='100%'");
//        Thread.sleep(600);
//    }
//}












//login/sarching three
//
//
//package PageObjects;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SeleniumTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//    static JavascriptExecutor js;
//    static Actions actions;
//
//    static Workbook workbook;
//    static Sheet loginSheet;
//    static Sheet searchSheet;
//    static DataFormatter formatter = new DataFormatter();
//
//    static String excelPath = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";
//    static boolean isLoggedIn = false;
//
//    public static void main(String[] args) throws Exception {
//
//        setupExcel();
//        setupDriver();
//        openAmazon();
//
//        runLoginTests();
//
//        if (isLoggedIn) {
//            runSearchTests();
//        }
//
//        saveExcel();
//        driver.quit();
//
//        System.out.println("\nALL TESTS COMPLETED SUCCESSFULLY");
//    }
//
//    // ================= EXCEL SETUP =================
//    private static void setupExcel() throws Exception {
//        FileInputStream fis = new FileInputStream(new File(excelPath));
//        workbook = new XSSFWorkbook(fis);
//
//        loginSheet = workbook.getSheet("LoginData");
//        searchSheet = workbook.getSheet("SearchData");
//
//        fis.close();
//        System.out.println("Excel loaded successfully");
//    }
//
//    private static void saveExcel() throws Exception {
//        FileOutputStream fos = new FileOutputStream(new File(excelPath));
//        workbook.write(fos);
//        fos.flush();
//        fos.close();
//        workbook.close();
//
//        System.out.println("Excel saved successfully");
//    }
//
//    // ================= SELENIUM SETUP =================
//    private static void setupDriver() {
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
//        options.addArguments("--disable-notifications");
//
//        driver = new ChromeDriver(options);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//        js = (JavascriptExecutor) driver;
//        actions = new Actions(driver);
//
//        System.out.println("Browser launched");
//    }
//
//    private static void openAmazon() {
//        driver.get("https://www.amazon.in/");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//        System.out.println("Amazon homepage loaded");
//    }
//
//    // ================= LOGIN TEST =================
//    private static void runLoginTests() {
//
//        System.out.println("\nLOGIN TEST STARTED");
//
//        for (int i = 1; i <= loginSheet.getLastRowNum(); i++) {
//
//            Row row = loginSheet.getRow(i);
//            if (row == null) continue;
//
//            String mobile = formatter.formatCellValue(row.getCell(0)).trim();
//            if (mobile.isEmpty()) continue;
//
//            System.out.println("\nTesting login with: " + mobile);
//
//            boolean result = performLogin(mobile);
//
//            // Always write result
//            Cell cell = row.getCell(1);
//            if (cell == null) {
//                cell = row.createCell(1);
//            }
//            cell.setCellValue(result ? "PASS" : "FAIL");
//
//            if (result) {
//                isLoggedIn = true;
//                break; // stop after first valid login
//            }
//        }
//    }
//
//    private static boolean performLogin(String mobile) {
//
//        try {
//            driver.get("https://www.amazon.in/");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//            WebElement accountList = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//            actions.moveToElement(accountList).perform();
//
//            WebElement signInBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[@id='nav-flyout-accountList']//a[contains(@href,'signin')]")));
//            signInBtn.click();
//
//            WebElement mobileInput = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));
//
//            mobileInput.clear();
//            mobileInput.sendKeys(mobile);
//            driver.findElement(By.id("continue")).click();
//
//            try {
//                wait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'Invalid mobile') or contains(text(),'Invalid email')]")));
//
//                System.out.println("❌ Invalid input detected: " + mobile);
//                return false;
//
//            } catch (TimeoutException e) {
//                System.out.println("OTP page opened for: " + mobile);
//                System.out.println("Enter OTP manually...");
//
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//
//                System.out.println("✅ Login successful");
//                return true;
//            }
//
//        } catch (Exception e) {
//            System.out.println("Login failed for: " + mobile);
//            return false;
//        }
//    }
//
//    // ================= SEARCH TEST =================
//    private static void runSearchTests() {
//
//        System.out.println("\nSEARCH TEST STARTED");
//
//        for (int i = 1; i <= searchSheet.getLastRowNum(); i++) {
//
//            Row row = searchSheet.getRow(i);
//            if (row == null) continue;
//
//            String keyword = formatter.formatCellValue(row.getCell(0)).trim();
//            if (keyword.isEmpty()) continue;
//
//            System.out.println("\nTesting search: " + keyword);
//
//            boolean result = performSearchAndCart(keyword);
//
//            Cell cell = row.getCell(1);
//            if (cell == null) {
//                cell = row.createCell(1);
//            }
//            cell.setCellValue(result ? "PASS" : "FAIL");
//        }
//    }
//
//    private static boolean performSearchAndCart(String keyword) {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
//
//            searchBox.clear();
//            searchBox.sendKeys(keyword);
//            searchBox.sendKeys(Keys.ENTER);
//
//            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("nav-logo-sprites")));
//            Thread.sleep(2000);
//
//            List<WebElement> products = driver.findElements(
//                    By.xpath("//div[@data-component-type='s-search-result']//h2//span"));
//
//            if (products.isEmpty()) {
//                return false;
//            }
//
//            WebElement firstProduct = products.get(0).findElement(By.xpath("./ancestor::a"));
//
//            String parentWindow = driver.getWindowHandle();
//            firstProduct.click();
//
//            Set<String> windows = driver.getWindowHandles();
//            for (String w : windows) {
//                if (!w.equals(parentWindow)) {
//                    driver.switchTo().window(w);
//                }
//            }
//
//            WebElement addToCartBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
//            addToCartBtn.click();
//
//            Thread.sleep(3000);
//
//            WebElement cartIcon = wait.until(
//                    ExpectedConditions.elementToBeClickable(By.id("nav-cart")));
//            cartIcon.click();
//
//            wait.until(ExpectedConditions.urlContains("cart"));
//
//            return true;
//
//        } catch (Exception e) {
//            return false;
//        }
//    }
//}















//package PageObjects;
//
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class SeleniumTest {
//
//    static WebDriver driver;
//    static WebDriverWait wait;
//    static JavascriptExecutor js;
//    static Actions actions;
//
//    static Workbook workbook;
//    static Sheet loginSheet;
//    static Sheet searchSheet;
//    static DataFormatter formatter = new DataFormatter();
//
//    static String excelPath = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";
//    static boolean isLoggedIn = false;
//
//    public static void main(String[] args) throws Exception {
//
//        setupExcel();
//        setupDriver();
//        openAmazon();
//
//        runLoginTests();
//
//        if (isLoggedIn) {
//            runSearchTests();
//        }
//
//        saveExcel();
//        driver.quit();
//
//        System.out.println("ALL TESTS COMPLETED SUCCESSFULLY");
//    }
//
//    // ================= EXCEL =================
//    public static void setupExcel() throws Exception {
//        FileInputStream fis = new FileInputStream(new File(excelPath));
//        workbook = new XSSFWorkbook(fis);
//
//        loginSheet = workbook.getSheet("LoginData");
//        searchSheet = workbook.getSheet("SearchData");
//
//        fis.close();
//        System.out.println("Excel loaded successfully");
//    }
//
//    public static void saveExcel() throws Exception {
//        FileOutputStream fos = new FileOutputStream(new File(excelPath));
//        workbook.write(fos);
//        fos.close();
//        workbook.close();
//        System.out.println("Excel saved successfully");
//    }
//
//    // ================= SELENIUM =================
//    public static void setupDriver() {
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--start-maximized");
//        options.addArguments("--disable-notifications");
//        options.addArguments("--disable-blink-features=AutomationControlled");
//        options.addArguments("--remote-allow-origins=*");
//
//        driver = new ChromeDriver(options);
//        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
//        js = (JavascriptExecutor) driver;
//        actions = new Actions(driver);
//
//        System.out.println("Browser launched");
//    }
//
//    public static void openAmazon() {
//        driver.get("https://www.amazon.in/");
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//        System.out.println("Amazon homepage loaded");
//    }
//
//    // ================= LOGIN =================
//    public static void runLoginTests() {
//
//        System.out.println("LOGIN TEST STARTED");
//
//        for (int i = 1; i <= loginSheet.getLastRowNum(); i++) {
//
//            Row row = loginSheet.getRow(i);
//            if (row == null) continue;
//
//            String mobile = formatter.formatCellValue(row.getCell(0)).trim();
//            if (mobile.isEmpty()) continue;
//
//            System.out.println("Testing login with: " + mobile);
//
//            boolean result = performLogin(mobile);
//
//            Cell cell = row.getCell(1);
//            if (cell == null) cell = row.createCell(1);
//            cell.setCellValue(result ? "PASS" : "FAIL");
//
//            if (result) {
//                isLoggedIn = true;
//                break;
//            }
//        }
//    }
//
//    public static boolean performLogin(String mobile) {
//
//        try {
//            driver.get("https://www.amazon.in/");
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
//
//            WebElement accountList = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//            actions.moveToElement(accountList).perform();
//
//            WebElement signInBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(
//                            By.xpath("//div[@id='nav-flyout-accountList']//a[contains(@href,'signin')]")));
//            signInBtn.click();
//
//            WebElement mobileInput = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));
//
//            mobileInput.clear();
//            mobileInput.sendKeys(mobile);
//            driver.findElement(By.id("continue")).click();
//
//            try {
//                WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
//                shortWait.until(ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//*[contains(text(),'Invalid mobile') or contains(text(),'Invalid email')]")));
//
//                System.out.println("Invalid input: " + mobile);
//                return false;
//
//            } catch (TimeoutException e) {
//                System.out.println("Valid number detected");
//                System.out.println("Enter OTP manually in browser");
//
//                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
//                System.out.println("Login successful");
//                return true;
//            }
//
//        } catch (Exception e) {
//            System.out.println("Login failed for: " + mobile);
//            return false;
//        }
//    }
//
//    // ================= SEARCH & CART =================
//    public static void runSearchTests() {
//
//        System.out.println("SEARCH TEST STARTED");
//
//        for (int i = 1; i <= searchSheet.getLastRowNum(); i++) {
//
//            Row row = searchSheet.getRow(i);
//            if (row == null) continue;
//
//            String keyword = formatter.formatCellValue(row.getCell(0)).trim();
//            if (keyword.isEmpty()) continue;
//
//            System.out.println("Testing search: " + keyword);
//
//            boolean result = performSearchAndCart(keyword);
//
//            Cell cell = row.getCell(1);
//            if (cell == null) cell = row.createCell(1);
//            cell.setCellValue(result ? "PASS" : "FAIL");
//        }
//    }
//
//    public static boolean performSearchAndCart(String keyword) {
//
//        try {
//            WebElement searchBox = wait.until(
//                    ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
//
//            searchBox.clear();
//            searchBox.sendKeys(keyword);
//            searchBox.sendKeys(Keys.ENTER);
//
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.s-main-slot")));
//
//            System.out.println("Results page loaded for: " + keyword);
//
//            List<WebElement> products = driver.findElements(
//                    By.xpath("//div[@data-component-type='s-search-result']//h2/ancestor::a"));
//
//            if (products.isEmpty()) {
//                System.out.println("No products found for: " + keyword);
//                return false;
//            }
//
//            WebElement firstProduct = products.get(0);
//            String parentWindow = driver.getWindowHandle();
//            firstProduct.click();
//
//            for (String win : driver.getWindowHandles()) {
//                if (!win.equals(parentWindow)) {
//                    driver.switchTo().window(win);
//                    break;
//                }
//            }
//
//            System.out.println("Product page opened");
//
//            By addToCartLocator = By.xpath(
//                    "//input[@id='add-to-cart-button']" +
//                    " | //span[@id='submit.add-to-cart']" +
//                    " | //button[contains(text(),'Add to cart')]" +
//                    " | //input[contains(@name,'submit.add')]"
//            );
//
//            WebElement addToCartBtn = wait.until(
//                    ExpectedConditions.elementToBeClickable(addToCartLocator));
//
//            js.executeScript("arguments[0].scrollIntoView(true);", addToCartBtn);
//            Thread.sleep(1000);
//
//            addToCartBtn.click();
//
//         // Wait until cart count becomes greater than 0
//            wait.until(driver -> {
//                String count = driver.findElement(By.id("nav-cart-count")).getText();
//                return !count.equals("0") && !count.isEmpty();
//            });
//
//            String cartCount = driver.findElement(By.id("nav-cart-count")).getText();
//            System.out.println("Item added to cart. Cart count: " + cartCount);
//
//
//            driver.close();
//            driver.switchTo().window(parentWindow);
//
//            return true;
//
//        } catch (Exception e) {
//            System.out.println("Add to cart failed f0or: " + keyword);
//            System.out.println(e.getMessage());
//            return false;
//        }
//    }
//}





















	
	
	
	
	
	package PageObjects;
	
	import java.io.File;
	import java.io.FileInputStream;
	import java.io.FileOutputStream;
	import java.time.Duration;
	import java.util.List;
	import java.util.Set;
	
	import org.apache.poi.ss.usermodel.*;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.Select;
	import org.openqa.selenium.support.ui.WebDriverWait;
	
	public class SeleniumTest {
	
	    static WebDriver driver;
	    static WebDriverWait wait;
	    static JavascriptExecutor js;
	    static Actions actions;
	
	    static Workbook workbook;
	    static Sheet loginSheet;
	    static Sheet searchSheet;
	    static DataFormatter formatter = new DataFormatter();
	
	    static String excelPath = System.getProperty("user.dir") + "/src/test/resources/TestData.xlsx";
	    static boolean isLoggedIn = false;
	
	    public static void main(String[] args) throws Exception {
	
	        setupExcel();
	        setupDriver();
	        openAmazon();
	        performNavigationTest();
	        runLoginTests();

	        if (isLoggedIn) {
	            performOrderTests();
	            performAddressTests();
	        }
	
	//        verifyHomePageElements();
	//        verifySidebar();
	//        selectAllCategoriesThenElectronics();
	//        clickMobilesAndAccessories();   
	//        applyAndClearFiltersOneByOne();
	
	
	      
	
	        // Go back to homepage before next test
	        driver.get("https://www.amazon.in/");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
	
	    
	
	//        verifyAutoSuggestion();
	//        verifyPagination();
	//        runSearchTests();
//	        searchMotoAndTestProductPage();
	
	
	
	//        runLoginTests();
	
	//        if (isLoggedIn) {
	//            runSearchTests();
	//            performLogout();
	//        }
	
	        saveExcel();
//	        driver.quit();
	
	        System.out.println("ALL TESTS COMPLETED SUCCESSFULLY");
	    }
	
	    // ================= DRIVER =================
	
	    public static void setupDriver() {
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--start-maximized");
	        options.addArguments("--disable-notifications");
	
	        driver = new ChromeDriver(options);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
	        js = (JavascriptExecutor) driver;
	        actions = new Actions(driver);
	
	        System.out.println("Browser launched");
	    }
	
	    public static void openAmazon() {
	        driver.get("https://www.amazon.in/");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites")));
	        System.out.println("Amazon homepage loaded");
	    }
	
	    // ================= HOME VALIDATION =================
	
	    public static void verifyHomePageElements() {
	
	        System.out.println("HOME PAGE VALIDATION");
	
	        System.out.println("Title: " + driver.getTitle());
	
	        if (driver.findElement(By.id("nav-logo-sprites")).isDisplayed())
	            System.out.println("Logo visible");
	
	        if (driver.findElement(By.id("twotabsearchtextbox")).isDisplayed())
	            System.out.println("Search box visible");
	
	        if (driver.findElement(By.id("nav-cart")).isDisplayed())
	            System.out.println("Cart icon visible");
	
	        if (driver.findElement(By.id("nav-orders")).isDisplayed())
	            System.out.println("Orders link visible");
	    }
	
	    // ================= SIDEBAR =================
	
	    public static void verifySidebar() {
	
	        System.out.println("SIDEBAR TEST");
	
	        WebElement menuIcon = wait.until(
	                ExpectedConditions.elementToBeClickable(By.id("nav-hamburger-menu")));
	
	        menuIcon.click();
	        System.out.println("Sidebar opened");
	
	        WebElement bestseller = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[contains(@href,'/gp/bestsellers')]")));
	
	        bestseller.click();
	
	        driver.navigate().back();
	
	        // Wait for homepage to load instead of Thread.sleep
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo")));
	
	        // Conditional closing
	        List<WebElement> closeBtn = driver.findElements(By.cssSelector(".hmenu-close-icon"));
	
	        if (!closeBtn.isEmpty() && closeBtn.get(0).isDisplayed()) {
	            closeBtn.get(0).click();
	            System.out.println("Sidebar was open and now closed");
	        } else {
	            System.out.println("Sidebar already closed");
	        }
	    }
	    
	    
	public static void selectAllCategoriesThenElectronics() {
	
	    System.out.println("DROPDOWN LOOP TEST STARTED");
	
	    try {
	
	        driver.get("https://www.amazon.in/");
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.id("nav-logo-sprites")));
	
	        Select select = new Select(
	                driver.findElement(By.id("searchDropdownBox")));
	
	        List<WebElement> options = select.getOptions();
	
	        System.out.println("Total categories: " + options.size());
	
	        for (int i = 0; i < options.size(); i++) {
	
	            select = new Select(driver.findElement(By.id("searchDropdownBox")));
	
	            String categoryName = select.getOptions().get(i).getText();
	            System.out.println("Category " + i + " : " + categoryName);
	
	            select.selectByIndex(i);
	            Thread.sleep(300);
	        }
	
	        System.out.println("All categories selected once");
	
	        // Final selection
	        select = new Select(driver.findElement(By.id("searchDropdownBox")));
	        select.selectByVisibleText("Electronics");
	
	        System.out.println("Final selection: Electronics");
	
	        driver.findElement(By.id("nav-search-submit-button")).click();
	
	        // Title validation instead of div wait
	        wait.until(ExpectedConditions.titleContains("Electronic"));
	
	        String title = driver.getTitle();
	        System.out.println("Page Title: " + title);
	
	        if (title.toLowerCase().contains("electronic")) {
	            System.out.println("Electronics page loaded successfully");
	        } else {
	            System.out.println("Electronics page NOT loaded");
	        }
	
	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("Dropdown test failed");
	    }
	}
	
	public static void clickMobilesAndAccessories() {
	
	    System.out.println("CLICKING MOBILES & ACCESSORIES");
	
	    try {
	
	        WebElement mobiles = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[text()='Mobiles & Accessories']/ancestor::a")));
	
	        mobiles.click();
	
	        wait.until(ExpectedConditions.titleContains("Mobile"));
	
	        System.out.println("Mobiles & Accessories page loaded successfully");
	
	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("Failed to click Mobiles & Accessories");
	    }
	}
	
	
	public static void applyAndClearFiltersOneByOne() {
	
	    System.out.println("APPLYING FILTERS ONE BY ONE");
	
	    try {
	
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("s-refinements")));
	
	        List<WebElement> filters = driver.findElements(
	                By.xpath("//div[@id='s-refinements']//a[.//input[@type='checkbox']]"));
	
	        System.out.println("Total Filters Found: " + filters.size());
	
	        for (int i = 0; i < filters.size(); i++) {
	
	            // Re-locate filters every time (important)
	            filters = driver.findElements(
	                    By.xpath("//div[@id='s-refinements']//a[.//input[@type='checkbox']]"));
	
	            WebElement filter = filters.get(i);
	
	            // Get visible filter name
	            String filterName = filter.getText().trim();
	
	            if (filterName.isEmpty()) continue;
	
	            System.out.println("Clicking Filter: " + filterName);
	
	            String oldUrl = driver.getCurrentUrl();
	
	            js.executeScript("arguments[0].scrollIntoView(true);", filter);
	            filter.click();
	
	            // Wait until URL changes
	            wait.until(ExpectedConditions.not(
	                    ExpectedConditions.urlToBe(oldUrl)));
	
	            System.out.println("Filter Applied: " + filterName);
	
	            Thread.sleep(1500);
	
	            // Clear filter (go back)
	            driver.navigate().back();
	
	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.id("s-refinements")));
	
	            System.out.println("Filter Cleared: " + filterName);
	            System.out.println("----------------------------------");
	        }
	
	        System.out.println("All filters tested successfully");
	
	    } catch (Exception e) {
	        System.out.println("Filter test failed");
	    }
	}
	
	
	
	
	
	    // ================= AUTO SUGGESTION =================
	
	    public static void verifyAutoSuggestion() {
	
	        System.out.println("AUTO SUGGESTION TEST");
	
	        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
	        searchBox.clear();
	        searchBox.sendKeys("Sam");
	
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("div.autocomplete-results-container")));
	
	        List<WebElement> suggestions = driver.findElements(
	                By.cssSelector("div.autocomplete-results-container div"));
	
	        System.out.println("Suggestions count: " + suggestions.size());
	    }
	
	    // ================= PAGINATION =================
	
	    public static void verifyPagination() {
	
	        System.out.println("PAGINATION TEST");
	
	        driver.findElement(By.id("twotabsearchtextbox")).clear();
	        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop", Keys.ENTER);
	
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("div.s-main-slot")));
	
	        WebElement page2 = driver.findElement(
	                By.xpath("//a[contains(@aria-label,'Go to page 2')]"));
	
	        page2.click();
	        System.out.println("Navigated to page 2");
	    }
	
	    // ================= LOGIN =================
	
	    public static void runLoginTests() {
	
	        System.out.println("LOGIN TEST STARTED");
	
	        for (int i = 1; i <= loginSheet.getLastRowNum(); i++) {
	
	            Row row = loginSheet.getRow(i);
	            if (row == null) continue;
	
	            String mobile = formatter.formatCellValue(row.getCell(0)).trim();
	            if (mobile.isEmpty()) continue;
	
	            System.out.println("Testing login with: " + mobile);
	
	            boolean result = performLogin(mobile);
	
	            Cell cell = row.getCell(1);
	            if (cell == null) cell = row.createCell(1);
	            cell.setCellValue(result ? "PASS" : "FAIL");
	
	            if (result) {
	                isLoggedIn = true;
	                break;
	            }
	        }
	    }
	
	    public static boolean performLogin(String mobile) {
	
	        try {
	            driver.get("https://www.amazon.in/");
	
	            WebElement accountList = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
	            actions.moveToElement(accountList).perform();
	
	            wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//a[contains(@href,'signin')]"))).click();
	
	            WebElement mobileInput = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));
	
	            mobileInput.clear();
	            mobileInput.sendKeys(mobile);
	            driver.findElement(By.id("continue")).click();
	            
	            
	
	            Thread.sleep(10000); // Manual OTP
	            
	            driver.findElement(By.xpath("//span[@id='auth-login-via-otp-btn']")).click();
	
	            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList")));
	            System.out.println("Login successful");
	            return true;
	
	        } catch (Exception e) {
	            System.out.println("Login failed");
	            return false;
	        }
	    }
	
	    
	    
	    
	    
	    // ================= SEARCH & CART =================
	
	    public static void runSearchTests() {
	
	        System.out.println("SEARCH TEST STARTED");
	
	        for (int i = 1; i <= searchSheet.getLastRowNum(); i++) {
	
	            Row row = searchSheet.getRow(i);
	            if (row == null) continue;
	
	            String keyword = formatter.formatCellValue(row.getCell(0)).trim();
	            if (keyword.isEmpty()) continue;
	
	            System.out.println("Testing search: " + keyword);
	
	            boolean result = performSearchAndCart(keyword);
	
	            Cell cell = row.getCell(1);
	            if (cell == null) cell = row.createCell(1);
	            cell.setCellValue(result ? "PASS" : "FAIL");
	        }
	    }
	
	    
	    
	public static boolean performSearchAndCart(String keyword) {
	
	    try {
	
	        WebElement searchBox = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.id("twotabsearchtextbox")));
	
	        searchBox.clear();
	        searchBox.sendKeys(keyword);
	        searchBox.sendKeys(Keys.ENTER);
	
	        // Wait for at least one search result
	        wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//div[@data-component-type='s-search-result']")));
	
	        System.out.println("Search results fully loaded for: " + keyword);
	
	        List<WebElement> products = driver.findElements(
	                By.xpath("//div[@data-component-type='s-search-result']//h2//span/ancestor::a"));
	
	        System.out.println("Products Found: " + products.size());
	
	        if (products.size() == 0) {
	            return false;
	        }
	
	        String parentWindow = driver.getWindowHandle();
	
	        WebElement firstProduct = products.get(0);
	
	        String productName = firstProduct.getText().trim();
	
	        if(productName.isEmpty()) {
	            productName = firstProduct.findElement(By.tagName("span")).getText();
	        }
	
	        System.out.println("First Product Name: " + productName);
	
	        js.executeScript("arguments[0].scrollIntoView(true);", firstProduct);
	
	        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
	
	        // Switch to new tab
	        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	
	        for (String win : driver.getWindowHandles()) {
	            if (!win.equals(parentWindow)) {
	                driver.switchTo().window(win);
	                break;
	            }
	        }
	
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.id("productTitle")));
	
	        System.out.println("Product page opened");
	
	        WebElement addToCart = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.id("add-to-cart-button")));
	
	        js.executeScript("arguments[0].scrollIntoView(true);", addToCart);
	        addToCart.click();
	
	        System.out.println("Added to cart successfully");
	
	        driver.close();
	        driver.switchTo().window(parentWindow);
	
	        return true;
	
	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	
	
public static void searchMotoAndTestProductPage() {

    try {

        WebElement searchBox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("twotabsearchtextbox")));

        searchBox.clear();
        searchBox.sendKeys("moto");
        System.out.println(searchBox.getAttribute("value"));
        searchBox.sendKeys(Keys.ENTER);
        
    

        // Wait for search results
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[@data-component-type='s-search-result']")));

        // Wait for product links
        List<WebElement> productLinks = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//div[@data-component-type='s-search-result']//h2/a"))
        );
        System.out.println("Total Products Found: " + productLinks.size());
        
        for (WebElement product : productLinks) {
            System.out.println(product.getText());
        }

        if (productLinks.size() == 0) {
            System.out.println("No products found");
            return;
        }

        WebElement firstProduct = productLinks.get(0);

        String parentWindow = driver.getWindowHandle();

        firstProduct.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parentWindow)) {
                driver.switchTo().window(win);
                break;
            }
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("productTitle")));

        System.out.println("Product page opened");

        verifyProductTitle();
        verifyProductPrice();
        verifyProductImages();
        verifyZoomFeature();
        verifyReviewsAndRating();
        selectQuantity();
        checkDeliveryDate();
        addToCart();
        clickBuyNow();
        addToWishlist();

        driver.close();
        driver.switchTo().window(parentWindow);

    } catch (Exception e) {
        e.printStackTrace();
    }
}
	
public static void verifyProductTitle() {

    WebElement title = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    By.id("productTitle")));

    System.out.println("Product Title: " + title.getText());
}
	    
	    
	    

public static void verifyProductPrice() {

    try {
        WebElement price = driver.findElement(
                By.xpath("//span[contains(@class,'a-price-whole')]"));

        System.out.println("Product Price: " + price.getText());
    } catch (Exception e) {
        System.out.println("Price not visible");
    }
}


public static void verifyProductImages() throws InterruptedException {

    List<WebElement> images = driver.findElements(
            By.xpath("//div[@id='altImages']//img"));

    System.out.println("Total images: " + images.size());

    for (WebElement img : images) {
        actions.moveToElement(img).perform();
        try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}

public static void verifyZoomFeature() {

    try {
        WebElement mainImage = driver.findElement(By.id("landingImage"));
        actions.moveToElement(mainImage).perform();
        System.out.println("Zoom feature checked");
    } catch (Exception e) {
        System.out.println("Zoom not available");
    }
}


public static void verifyReviewsAndRating() {

    try {
        WebElement rating = driver.findElement(
                By.xpath("//span[contains(@class,'a-icon-alt')]"));

        System.out.println("Rating: " + rating.getText());

        WebElement reviews = driver.findElement(
                By.id("acrCustomerReviewText"));

        System.out.println("Reviews: " + reviews.getText());

    } catch (Exception e) {
        System.out.println("Rating/Reviews not found");
    }
}



public static void selectQuantity() {

    try {
        Select qty = new Select(driver.findElement(By.id("quantity")));
        qty.selectByVisibleText("2");
        System.out.println("Quantity set to 2");
    } catch (Exception e) {
        System.out.println("Quantity dropdown not available");
    }
}



public static void checkDeliveryDate() {

    try {
        WebElement pin = driver.findElement(By.id("GLUXZipUpdateInput"));
        pin.clear();
        pin.sendKeys("500081");

        driver.findElement(By.id("GLUXZipUpdate")).click();

        Thread.sleep(3000);

        WebElement delivery = driver.findElement(
                By.id("mir-layout-DELIVERY_BLOCK-slot-PRIMARY_DELIVERY_MESSAGE_LARGE"));

        System.out.println("Delivery Info: " + delivery.getText());

    } catch (Exception e) {
        System.out.println("Delivery date check failed");
    }
}


public static void addToCart() {

    try {
        WebElement addToCart = driver.findElement(By.id("add-to-cart-button"));
        addToCart.click();
        System.out.println("Product added to cart");
    } catch (Exception e) {
        System.out.println("Add to Cart failed");
    }
}



public static void clickBuyNow() {

    try {
        WebElement buyNow = driver.findElement(By.id("buy-now-button"));
        buyNow.click();
        System.out.println("Buy Now clicked");
        driver.navigate().back();
    } catch (Exception e) {
        System.out.println("Buy Now not available");
    }
}




public static void addToWishlist() {

    try {
        WebElement wishlist = driver.findElement(
                By.id("wishListMainButton"));
        wishlist.click();
        System.out.println("Added to Wishlist");
    } catch (Exception e) {
        System.out.println("Wishlist not available (Login required)");
    }
}
	    
	    
	    // ================= LOGOUT =================
	
	    public static void performLogout() {
	
	        System.out.println("LOGOUT TEST");
	
	        WebElement account = driver.findElement(By.id("nav-link-accountList"));
	        actions.moveToElement(account).perform();
	
	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.id("nav-item-signout"))).click();
	
	        System.out.println("User logged out");
	    }
	    
	    
	    
	 // ================= NAVIGATION =================

	    public static void performNavigationTest() {

	        try {

	            System.out.println("NAVIGATION TEST STARTED");

	            // Step 1: Search something
	            WebElement searchBox = wait.until(
	                    ExpectedConditions.elementToBeClickable(
	                            By.id("twotabsearchtextbox")));

	            searchBox.clear();
	            searchBox.sendKeys("Laptop");
	            searchBox.sendKeys(Keys.ENTER);

	            wait.until(ExpectedConditions.titleContains("Laptop"));

	            String searchPageTitle = driver.getTitle();
	            System.out.println("Search Page Title: " + searchPageTitle);

	            // Step 2: BACK
	            driver.navigate().back();

	            wait.until(ExpectedConditions.titleContains("Amazon"));
	            System.out.println("Back button working successfully");

	            // Step 3: FORWARD
	            driver.navigate().forward();

	            wait.until(ExpectedConditions.titleContains("Laptop"));
	            System.out.println("Forward button working successfully");

	            // Step 4: REFRESH
	            driver.navigate().refresh();

	            wait.until(ExpectedConditions.titleContains("Laptop"));
	            System.out.println("Refresh button working successfully");

	            System.out.println("NAVIGATION TEST COMPLETED SUCCESSFULLY");

	        } catch (Exception e) {
	            e.printStackTrace();
	            System.out.println("Navigation test failed");
	        }
	    }
	    
	    
	 // ================= ORDER MODULE =================

	    public static void openMyOrders() {

	        try {
	            System.out.println("Opening My Orders page");

	            WebElement account = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            By.id("nav-link-accountList")));

	            actions.moveToElement(account).perform();

	            wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//span[text()='Your Orders']"))).click();

	            wait.until(ExpectedConditions.titleContains("Your Orders"));

	            System.out.println("My Orders page opened successfully");

	        } catch (Exception e) {
	            System.out.println("Failed to open My Orders page");
	        }
	    }
	    
	    
	    public static void verifyOrderID() {

	        try {

	            WebElement orderId = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            By.xpath("//span[contains(text(),'Order #')]")));

	            String idText = orderId.getText();
	            System.out.println("Order ID Found: " + idText);

	            if (idText.contains("Order")) {
	                System.out.println("Order ID verified successfully");
	            }

	        } catch (Exception e) {
	            System.out.println("No order ID found");
	        }
	    }
	    
	    
	    
	    public static void trackOrder() {

	        try {

	            WebElement trackBtn = wait.until(
	                    ExpectedConditions.elementToBeClickable(
	                            By.xpath("//a[contains(text(),'Track package')]")));

	            trackBtn.click();

	            System.out.println("Track Order page opened");

	            driver.navigate().back();

	        } catch (Exception e) {
	            System.out.println("Track option not available");
	        }
	    }
	    
	    
	    public static void cancelOrderCheck() {

	        try {

	            WebElement cancelBtn = wait.until(
	                    ExpectedConditions.elementToBeClickable(
	                            By.xpath("//a[contains(text(),'Cancel items')]")));

	            cancelBtn.click();

	            System.out.println("Cancel Order page opened");

	            driver.navigate().back();

	        } catch (Exception e) {
	            System.out.println("Cancel option not available");
	        }
	    }
	    
	    
	    
	    public static void checkInvoiceOption() {

	        try {

	            WebElement invoice = driver.findElement(
	                    By.xpath("//a[contains(text(),'Invoice')]"));

	            System.out.println("Invoice option available");

	        } catch (Exception e) {
	            System.out.println("Invoice not available");
	        }
	    }
	    
	    
	    public static void performOrderTests() {

	        openMyOrders();
	        verifyOrderID();
	        trackOrder();
	        cancelOrderCheck();
	        checkInvoiceOption();

	        System.out.println("ORDER TESTS COMPLETED");
	    }
	    
	    
	    
	    
	    
	    
	    
	 // ================= ADDRESS MODULE =================

	    public static void openAddressPage() {

	        try {

	            System.out.println("Opening Address Page");

	            WebElement account = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(
	                            By.id("nav-link-accountList")));

	            actions.moveToElement(account).perform();

	            wait.until(ExpectedConditions.elementToBeClickable(
	                    By.xpath("//span[text()='Your Addresses']"))).click();

	            wait.until(ExpectedConditions.titleContains("Your Addresses"));

	            System.out.println("Address page opened successfully");

	        } catch (Exception e) {
	            System.out.println("Failed to open Address page");
	        }
	    }
	    
	    public static void addNewAddress() {

	        try {

	            System.out.println("Adding new address");

	            wait.until(ExpectedConditions.elementToBeClickable(
	                    By.id("ya-myab-address-add-link"))).click();

	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.id("address-ui-widgets-enterAddressFullName")));

	            driver.findElement(By.id("address-ui-widgets-enterAddressFullName"))
	                    .sendKeys("Test User");

	            driver.findElement(By.id("address-ui-widgets-enterAddressPhoneNumber"))
	                    .sendKeys("9999999999");

	            driver.findElement(By.id("address-ui-widgets-enterAddressPostalCode"))
	                    .sendKeys("500081");

	            driver.findElement(By.id("address-ui-widgets-enterAddressLine1"))
	                    .sendKeys("Test Street");

	            driver.findElement(By.id("address-ui-widgets-enterAddressCity"))
	                    .sendKeys("Hyderabad");

	            Select state = new Select(
	                    driver.findElement(By.id("address-ui-widgets-enterAddressStateOrRegion")));
	            state.selectByVisibleText("Telangana");

	            System.out.println("Address form filled successfully");

	            // ⚠ If you want to save:
	            // driver.findElement(By.xpath("//input[@aria-labelledby='address-ui-widgets-form-submit-button-announce']")).click();

	        } catch (Exception e) {
	            System.out.println("Add address failed");
	        }
	    }
	    
	    
	    
	    
	    
	    public static void editAddress() {

	        try {

	            WebElement editBtn = wait.until(
	                    ExpectedConditions.elementToBeClickable(
	                            By.xpath("//a[contains(text(),'Edit')]")));

	            editBtn.click();

	            wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.id("address-ui-widgets-enterAddressFullName")));

	            WebElement name = driver.findElement(
	                    By.id("address-ui-widgets-enterAddressFullName"));

	            name.clear();
	            name.sendKeys("Updated Test User");

	            System.out.println("Edit address page opened and modified");

	        } catch (Exception e) {
	            System.out.println("Edit address option not available");
	        }
	    }
	    
	    
	    
	    public static void selectAddress() {

	        try {

	            WebElement radio = wait.until(
	                    ExpectedConditions.elementToBeClickable(
	                            By.xpath("//input[@type='radio']")));

	            radio.click();

	            System.out.println("Address selected successfully");

	        } catch (Exception e) {
	            System.out.println("Address selection failed");
	        }
	    }
	    
	    
	    
	    public static void verifyDefaultAddress() {

	        try {

	            WebElement defaultLabel = driver.findElement(
	                    By.xpath("//span[contains(text(),'Default')]"));

	            if (defaultLabel.isDisplayed()) {
	                System.out.println("Default address verified successfully");
	            }

	        } catch (Exception e) {
	            System.out.println("Default address not found");
	        }
	    }
	    
	    
	    public static void performAddressTests() {

	        openAddressPage();
	        verifyDefaultAddress();
	        addNewAddress();
	        editAddress();
	        selectAddress();

	        System.out.println("ADDRESS TESTS COMPLETED");
	    }
	    
	    
	    
	    
	    
	    
	    
	    
	    
	
	    // ================= EXCEL =================
	
	    public static void setupExcel() throws Exception {
	        FileInputStream fis = new FileInputStream(new File(excelPath));
	        workbook = new XSSFWorkbook(fis);
	
	        loginSheet = workbook.getSheet("LoginData");
	        searchSheet = workbook.getSheet("SearchData");
	
	        fis.close();
	        System.out.println("Excel loaded successfully");
	    }
	
	    public static void saveExcel() throws Exception {
	        FileOutputStream fos = new FileOutputStream(new File(excelPath));
	        workbook.write(fos);
	        fos.close();
	        workbook.close();
	        System.out.println("Excel saved successfully");
	    }
	}



























































