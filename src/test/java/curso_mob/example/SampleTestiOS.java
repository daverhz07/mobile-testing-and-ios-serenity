package curso_mob.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.junit.jupiter.api.BeforeEach;
import  org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import  static  org.junit.jupiter.api.Assertions.assertTrue;

public class SampleTestiOS {

    private AppiumDriver driver;

    @BeforeEach
    public void configuracionAppium() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions()
                .setPlatformName("iOS")
                .setUdid("ABA593C4-37E0-4AD9-AEEE-901769B69CF0")
                .setPlatformVersion("26.2")
                .setBundleId("com.apple.Passbook")
                .setAutoAcceptAlerts(true);


        driver = new IOSDriver(new URL("http://127.0.0.1:4723/"),options);
    }


    @Test
    void sampleTestSerenity(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement botonObtener = wait.until(
                ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("(//XCUIElementTypeStaticText[@name='Obtener'])[2]"))
        );

        botonObtener.click();
    }
}