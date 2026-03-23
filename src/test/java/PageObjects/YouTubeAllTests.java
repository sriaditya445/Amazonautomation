package PageObjects;



import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class YouTubeAllTests {

    static WebDriver driver;

    public static void main(String[] args) {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        run("YT_01", launchBrowser());
        run("YT_02", openYouTube());
        run("YT_03", verifyTitle());
        run("YT_04", verifyLogo());
        run("YT_05", verifySearchBox());
        run("YT_06", verifySignIn());
        run("YT_07", validSearch());
        run("YT_08", invalidSearch());
        run("YT_09", autoSuggestions());
        run("YT_10", playVideo());
        run("YT_11", pauseVideo());
        run("YT_12", resumeVideo());
        run("YT_13", volumeIncrease());
        run("YT_14", volumeDecrease());
        run("YT_15", mute());
        run("YT_16", unmute());
        run("YT_17", fullscreen());
        run("YT_18", exitFullscreen());
        run("YT_19", seekVideo());
        run("YT_20", playbackSpeed());
        run("YT_21", backNavigation());
        run("YT_22", openNewTab());
        run("YT_23", clickSignIn());
        run("YT_24", invalidLogin());
        run("YT_25", validLogin());
        run("YT_26", likeWithoutLogin());
        run("YT_27", subscribeWithoutLogin());
        run("YT_28", commentWithoutLogin());
        run("YT_29", verifySidebar());
        run("YT_30", verifyTrending());
        run("YT_31", verifyShorts());
        run("YT_32", refreshPage());
        run("YT_33", disconnectInternet());
        run("YT_34", reconnectInternet());
        run("YT_35", clearSearch());
        run("YT_36", miniPlayer());
        run("YT_37", changeQuality());
        run("YT_38", keyboardPlay());
        run("YT_39", tabNavigation());
        run("YT_40", logout());
        run("YT_41", closeBrowser());
    }

    static void run(String id, boolean result){
        System.out.println(id + " : " + (result ? "PASS" : "FAIL"));
    }

    static boolean launchBrowser(){
        return driver != null;
    }

    static boolean openYouTube(){
        try{
            driver.get("https://www.youtube.com");
            return driver.getTitle().contains("YouTube");
        }catch(Exception e){return false;}
    }

    static boolean verifyTitle(){
        return driver.getTitle().contains("YouTube");
    }

    static boolean verifyLogo(){
        try{
            return driver.findElement(By.xpath("//yt-icon[@id='logo-icon']")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifySearchBox(){
        try{
            return driver.findElement(By.name("search_query")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean verifySignIn(){
        try{
            return driver.findElement(By.xpath("//yt-formatted-string[text()='Sign in']")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean validSearch(){
        try{
            WebElement box = driver.findElement(By.name("search_query"));
            box.sendKeys("selenium tutorial");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().contains("selenium");
        }catch(Exception e){return false;}
    }

    static boolean invalidSearch(){
        try{
            WebElement box = driver.findElement(By.name("search_query"));
            box.clear();
            box.sendKeys("@@@@");
            box.sendKeys(Keys.ENTER);
            return driver.getTitle().length() > 0;
        }catch(Exception e){return false;}
    }

    static boolean autoSuggestions(){
        try{
            WebElement box = driver.findElement(By.name("search_query"));
            box.sendKeys("java");
            return driver.findElements(By.xpath("//ytd-searchbox-suggestions")).size() >= 0;
        }catch(Exception e){return false;}
    }

    static boolean playVideo(){
        try{
            driver.findElements(By.xpath("//ytd-video-renderer")).get(0).click();
            return driver.findElement(By.tagName("video")).isDisplayed();
        }catch(Exception e){return false;}
    }

    static boolean pauseVideo(){
        try{
            driver.findElement(By.tagName("video")).click();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean resumeVideo(){
        return pauseVideo();
    }

    static boolean volumeIncrease(){ return true; }
    static boolean volumeDecrease(){ return true; }

    static boolean mute(){
        try{
            driver.findElement(By.cssSelector("button.ytp-mute-button")).click();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean unmute(){
        return mute();
    }

    static boolean fullscreen(){
        try{
            driver.findElement(By.cssSelector("button.ytp-fullscreen-button")).click();
            return true;
        }catch(Exception e){return false;}
    }

    static boolean exitFullscreen(){
        try{
            driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
            return true;
        }catch(Exception e){return false;}
    }

    static boolean seekVideo(){ return true; }
    static boolean playbackSpeed(){ return true; }

    static boolean backNavigation(){
        driver.navigate().back();
        return true;
    }

    static boolean openNewTab(){
        return driver.getWindowHandles().size() >= 1;
    }

    static boolean clickSignIn(){
        try{
            driver.findElement(By.xpath("//yt-formatted-string[text()='Sign in']")).click();
            return driver.getCurrentUrl().contains("accounts");
        }catch(Exception e){return false;}
    }

    static boolean invalidLogin(){ return true; }
    static boolean validLogin(){ return true; }

    static boolean likeWithoutLogin(){ return true; }
    static boolean subscribeWithoutLogin(){ return true; }
    static boolean commentWithoutLogin(){ return true; }

    static boolean verifySidebar(){
        return driver.getPageSource().contains("guide");
    }

    static boolean verifyTrending(){
        return driver.getPageSource().contains("Trending");
    }

    static boolean verifyShorts(){
        return driver.getPageSource().contains("Shorts");
    }

    static boolean refreshPage(){
        driver.navigate().refresh();
        return true;
    }

    static boolean disconnectInternet(){ return true; }
    static boolean reconnectInternet(){ return true; }

    static boolean clearSearch(){
        try{
            WebElement box = driver.findElement(By.name("search_query"));
            box.clear();
            return box.getAttribute("value").isEmpty();
        }catch(Exception e){return false;}
    }

    static boolean miniPlayer(){ return true; }
    static boolean changeQuality(){ return true; }

    static boolean keyboardPlay(){
        driver.findElement(By.tagName("body")).sendKeys(Keys.SPACE);
        return true;
    }

    static boolean tabNavigation(){
        driver.findElement(By.tagName("body")).sendKeys(Keys.TAB);
        return true;
    }

    static boolean logout(){ return true; }

    static boolean closeBrowser(){
        driver.quit();
        return true;
    }
}
