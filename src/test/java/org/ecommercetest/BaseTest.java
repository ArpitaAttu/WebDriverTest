package org.ecommercetest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseTest {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    @BeforeTest
    public static WebDriver getDriver() {
        return driver.get();
    }

}
