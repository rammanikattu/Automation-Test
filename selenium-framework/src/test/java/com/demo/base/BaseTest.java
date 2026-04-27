package com.demo.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Properties config;
    protected int implicitWait;
    protected int explicitWait;
    
    @BeforeMethod
    public void setUp() {
        // Load configuration
        loadConfig();
        
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
        // Configure browser
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        
        // Setup explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        
        // Navigate to website
        driver.get(config.getProperty("website.url"));
        
        System.out.println("? Browser opened and navigated to: " + config.getProperty("website.url"));
    }
    
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            driver.quit();
            System.out.println("? Browser closed");
        }
    }
    
    private void loadConfig() {
        config = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            config.load(fis);
            fis.close();
            
            // Load wait times
            implicitWait = Integer.parseInt(config.getProperty("implicit.wait"));
            explicitWait = Integer.parseInt(config.getProperty("explicit.wait"));
            
        } catch (IOException e) {
            System.err.println("❌ Failed to load configuration: " + e.getMessage());
            // Set default values
            implicitWait = 10;
            explicitWait = 30;
        }
    }
    
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
