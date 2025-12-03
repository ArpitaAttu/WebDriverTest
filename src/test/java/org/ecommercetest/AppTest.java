package org.ecommercetest;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;


/**
 * Unit test for simple App.
 */
public class AppTest extends BaseTest {
    WebDriver driver = new ChromeDriver();

    @Test
    public void Test1() throws IOException
    {
        driver.get("https://www.amazon.in/amazonpay/home?ref_=nav_cs_apay");
        driver.findElement(By.linkText("Add Money")).click();

        System.out.println("Click on Add Money");

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("C:\\Users\\Attu\\IdeaProjects\\SeleniumFramework\\screenshot.png"));
        driver.close();
    }
}
