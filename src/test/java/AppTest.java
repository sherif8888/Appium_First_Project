import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppTest {

    static AppiumDriver driver;

    public static void main(String[] args) throws MalformedURLException {
        openMobileApp();
    }

    public static void openMobileApp() throws MalformedURLException {

        DesiredCapabilities cap = new DesiredCapabilities();

        cap.setCapability("deviceName", "Galaxy A12");
        cap.setCapability("udid", "R58R430PJ7M");
        cap.setCapability("platformName", "Android");
        cap.setCapability("platformVersion", "12");
        cap.setCapability("automationName", "UiAutomator2");
        cap.setCapability("appPackage", "com.reddit.frontpage");
        cap.setCapability("appActivity", "com.reddit.launch.main.MainActivity");

        URL url = new URL("http://127.0.0.1:4723/");
        driver = new AppiumDriver(url, cap);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.xpath("//android.view.View[@resource-id=\"main_top_app_bar_search\"]/android.view.View/android.view.View/android.widget.Button")
        ));
        searchBtn.click();

        WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                AppiumBy.className("android.widget.EditText")
        ));
        searchBox.sendKeys("Egypt");


        WebElement csearchBtn = wait.until(ExpectedConditions.elementToBeClickable(
                 AppiumBy.xpath("(//android.widget.TextView[@text=\"egypt\"])[1]")
        ));
        csearchBtn.click();

        System.out.println("app start");
    }
}
