package com.test;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open Google
        driver.get("https://www.google.com");

        // Locate search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Type search text
        searchBox.sendKeys("Lead College Autonomous");

        // Press Enter
        searchBox.sendKeys(Keys.ENTER);

        // Wait for 5 seconds to view results
        Thread.sleep(5000);

        System.out.println("Search completed successfully.");

        // Close browser
        driver.quit();
    }
}