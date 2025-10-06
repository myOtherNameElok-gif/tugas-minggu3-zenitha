package com.juaracoding.labs;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.HttpCommandExecutor;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

/**
 * Unit test for simple App.
 */
public class AppTest {
    private AndroidDriver driver;
    private UiAutomator2Options options;
    

    @BeforeClass
    public void setUp() throws MalformedURLException{
        options = new UiAutomator2Options();
        options.setCapability("appium:deviceName", "10DD7U0A6J00081");
        options.setCapability("platformName", "Android");
        options.setCapability("appium:automationName", "UiAutomator2");
        options.setCapability("appium:appPackage", "com.google.android.calculator");
        options.setCapability("appium:appActivity", "com.android.calculator2.Calculator");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723") , options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.hideKeyboard();
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(4000);
        driver.quit();
   }
}
