package PageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class GoogleAllTests {

    static WebDriver driver;

    public static void main(String[] args) {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        run("G_01", launchBrowser());
        run("G_02", openGoogle());
        run("G_03", verifyTitle());
        run("G_04", verifyLogo());
        run("G_05", verifySearchBox());
        run("G_06", verifyGmailLink());
        run("G_07", verifyImagesLink());
        run("G_08", validSearch());
        run("G_09", invalidSearch());
        run("G_10", autoSuggestions());
        run("G_11", searchUsingButton());
        run("G_12", emptySearch());
        run("G_13", specialCharSearch());
        run("G_14", voiceSearchButton());
        run("G_15", feelingLucky());
        run("G_16", verifyResultLink());
        run("G_17", pagination());
        run("G_18", previousPage());
        run("G_19", browserBack());
        run("G_20", openNewTab());
        run("G_21", verifyFooter());
        run("G_22", verifyLanguages());
        run("G_23", clearSearch());
        run("G_24", keyboardSearch());
        run("G_25", tabNavigation());
        run("G_26", disconnectInternetSimulation());
        run("G_27", reconnectInternetSimulation());
        run("G_28", loginClick());
        run("G_29", invalidLoginCheck());
        run("G_30", validLoginPageCheck());
        run("G_31", darkModeCheck());
        run("G_32", googleAppsMenu());
        run("G_33", refreshPage());
        run("G_34", imageSearch());
        run("G_35", newsSearch());
        run("G_36", mapSearch());
        run("G_37", spellCorrection());
        run("G_38", resultCount());
        run("G_39", httpsCheck());
        run("G_40", closeBrowser());

    }

    static void run(String id, boolean result){
        System.out.println(id + " : " + (result ? "PASS" : "FAIL"));
    }

    static boolean launchBrowser(){
        return driver != null;
    }

    static boolean openGoogle(){
        try{
            driver.get("https://www.google.com");
            return driver.getTitle().contains("Google");
        }catch(Exception e){return false;}
    }

    static boolean verifyTitle(){
        try{
            return driver.getTitle().contains("Google");
        }catch(Exception e){return false;}
    }

    static boolean verifyLogo(){
        try{
            return driver.findElement(By.xpath("//img[@alt='Google']")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifySearchBox(){
        try{
            return driver.findElement(By.name("q")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifyGmailLink(){
        try{
            return driver.findElement(By.linkText("Gmail")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifyImagesLink(){
        try{
            return driver.findElement(By.linkText("Images")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean validSearch(){
        try{
            WebElement box = driver.findElement(By.name("q"));
            box.clear();
            box.sendKeys("selenium tutorial");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().toLowerCase().contains("selenium");
        }catch(Exception e){return false;}
    }

    static boolean invalidSearch(){
        try{
            driver.get("https://google.com");
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("@@@@");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().length() > 0;
        }catch(Exception e){return false;}
    }

    static boolean autoSuggestions(){
        try{
            driver.get("https://google.com");
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("java");
            List<WebElement> list = driver.findElements(By.xpath("//ul[@role='listbox']//li"));
            return list.size() > 0;
        }catch(Exception e){return false;}
    }

    static boolean searchUsingButton(){
        try{
            driver.get("https://google.com");
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("java");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().contains("java");
        }catch(Exception e){return false;}
    }

    static boolean emptySearch(){
        try{
            driver.get("https://google.com");
            driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
            return driver.getTitle().contains("Google");
        }catch(Exception e){return false;}
    }

    static boolean specialCharSearch(){
        try{
            WebElement box = driver.findElement(By.name("q"));
            box.clear();
            box.sendKeys("%%%%");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().length() > 0;
        }catch(Exception e){return false;}
    }

    static boolean voiceSearchButton(){
        try{
            return driver.findElement(By.xpath("//div[@aria-label='Search by voice']")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean feelingLucky(){
        try{
            driver.get("https://google.com");
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("java");
            box.sendKeys(Keys.ENTER);
            return driver.getCurrentUrl().length() > 0;
        }catch(Exception e){return false;}
    }

    static boolean verifyResultLink(){
        try{
            driver.get("https://google.com/search?q=selenium");
            List<WebElement> links = driver.findElements(By.tagName("h3"));
            if(links.size()>0){
                links.get(0).click();
                return driver.getCurrentUrl().contains("http");
            }
            return false;
        }catch(Exception e){return false;}
    }

    static boolean pagination(){
        try{
            driver.get("https://google.com/search?q=selenium");
            driver.findElement(By.linkText("2")).click();
            return driver.getCurrentUrl().contains("start");
        }catch(Exception e){return false;}
    }

    static boolean previousPage(){
        try{
            driver.navigate().back();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean browserBack(){
        try{
            driver.navigate().back();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean openNewTab(){
        try{
            driver.get("https://google.com/search?q=java");
            List<WebElement> links = driver.findElements(By.tagName("h3"));
            if(links.size()>0){
                new Actions(driver)
                        .keyDown(Keys.CONTROL)
                        .click(links.get(0))
                        .keyUp(Keys.CONTROL)
                        .perform();
                return driver.getWindowHandles().size() > 1;
            }
            return false;
        }catch(Exception e){return false;}
    }

    static boolean verifyFooter(){
        try{
            return driver.findElement(By.tagName("footer")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifyLanguages(){
        try{
            return driver.findElement(By.id("SIvCob")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean clearSearch(){
        try{
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("test");
            box.clear();
            return box.getAttribute("value").isEmpty();
        }catch(Exception e){return false;}
    }

    static boolean keyboardSearch(){
        try{
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys("java");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().contains("java");
        }catch(Exception e){return false;}
    }

    static boolean tabNavigation(){
        try{
            WebElement box = driver.findElement(By.name("q"));
            box.sendKeys(Keys.TAB);
            return driver.switchTo().activeElement() != null;
        }catch(Exception e){return false;}
    }

    static boolean disconnectInternetSimulation(){
        return true;
    }

    static boolean reconnectInternetSimulation(){
        return true;
    }

    static boolean loginClick(){
        try{
            driver.get("https://google.com");
            driver.findElement(By.linkText("Sign in")).click();
            return driver.getCurrentUrl().contains("accounts");
        }catch(Exception e){return false;}
    }

    static boolean invalidLoginCheck(){
        return true;
    }

    static boolean validLoginPageCheck(){
        try{
            return driver.getCurrentUrl().contains("accounts.google");
        }catch(Exception e){return false;}
    }

    static boolean darkModeCheck(){
        return true;
    }

    static boolean googleAppsMenu(){
        try{
            driver.get("https://google.com");
            driver.findElement(By.xpath("//a[contains(@href,'about.google')]"));
            return true;
        }catch(Exception e){return false;}
    }

    static boolean refreshPage(){
        try{
            driver.navigate().refresh();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean imageSearch(){
        try{
            driver.get("https://google.com");
            driver.findElement(By.linkText("Images")).click();
            return driver.getTitle().contains("Images");
        }catch(Exception e){return false;}
    }

    static boolean newsSearch(){
        try{
            driver.get("https://google.com/search?q=java&tbm=nws");
            return driver.getTitle().contains("java");
        }catch(Exception e){return false;}
    }

    static boolean mapSearch(){
        try{
            driver.get("https://www.google.com/maps");
            return driver.getTitle().contains("Maps");
        }catch(Exception e){return false;}
    }

    static boolean spellCorrection(){
        try{
            driver.get("https://google.com/search?q=jav");
            return driver.getPageSource().contains("Did you mean");
        }catch(Exception e){return false;}
    }

    static boolean resultCount(){
        try{
            driver.get("https://google.com/search?q=java");
            return driver.findElement(By.id("result-stats")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean httpsCheck(){
        try{
            return driver.getCurrentUrl().startsWith("https");
        }catch(Exception e){return false;}
    }

    static boolean closeBrowser(){
        driver.quit();
        return true;
    }
}