package com.juaracoding.labs.catalogs;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class InventoryTest {

private AppiumDriver driver;

@BeforeClass
public void setUp() throws MalformedURLException {
    DesiredCapabilities caps = new DesiredCapabilities();
    caps.setCapability("platformName", "Android");
    caps.setCapability("automationName", "UiAutomator2");
    caps.setCapability("deviceName", "emulator-5554"); 
    caps.setCapability("appPackage", "com.saucelabs.mydemoapp.rn"); 
    caps.setCapability("appActivity", "com.saucelabs.mydemoapp.rn.MainActivity");

    driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
}

@Test
public void testOpenInventory() throws InterruptedException {

    WebElement menuBtn = driver.findElement(AppiumBy.accessibilityId("open menu"));
    menuBtn.click();


    WebElement loginBtn = driver.findElement(AppiumBy.accessibilityId("menu item log in"));
    loginBtn.click();

    WebElement usernameField = driver.findElement(AppiumBy.accessibilityId("Username input field"));
    WebElement passwordField = driver.findElement(AppiumBy.accessibilityId("Password input field"));
    WebElement loginSubmit = driver.findElement(AppiumBy.accessibilityId("Login button"));

    usernameField.sendKeys("bob@example.com");
    passwordField.sendKeys("10203040");
    loginSubmit.click();

    Thread.sleep(2000);

    WebElement inventoryTitle = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Products']"));
    Assert.assertTrue(inventoryTitle.isDisplayed(), "Inventory page tidak muncul!");
}

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
}


}
