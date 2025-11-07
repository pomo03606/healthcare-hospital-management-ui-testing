package com.healthcare.hospital.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.time.Duration;

public class BaseTest {
    
    protected WebDriver driver;
    protected Properties config;
    
    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(String browser) {
        loadConfiguration();
        initializeDriver(browser != null ? browser : config.getProperty("selenium.browser", "chrome"));
        configureDriver();
    }
    
    private void loadConfiguration() {
        config = new Properties();
        try {
            FileInputStream configFile = new FileInputStream("config/ui-test.properties");
            config.load(configFile);
            configFile.close();
        } catch (IOException e) {
            System.err.println("Failed to load configuration file: " + e.getMessage());
            // Load default properties
            setDefaultProperties();
        }
    }
    
    private void setDefaultProperties() {
        config.setProperty("hospital.app.url", "https://hospital-ui.healthsystem.com");
        config.setProperty("selenium.browser", "chrome");
        config.setProperty("selenium.headless", "false");
        config.setProperty("selenium.implicit.wait", "10");
        config.setProperty("selenium.page.load.timeout", "30");
        config.setProperty("hospital.admin.username", "admin@hospital.com");
        config.setProperty("hospital.admin.password", "TestAdmin123!");
    }
    
    private void initializeDriver(String browserName) {
        switch (browserName.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                if (Boolean.parseBoolean(config.getProperty("selenium.headless", "false"))) {
                    chromeOptions.addArguments("--headless");
                }
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--disable-gpu");
                chromeOptions.addArguments("--window-size=1920,1080");
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (Boolean.parseBoolean(config.getProperty("selenium.headless", "false"))) {
                    firefoxOptions.addArguments("--headless");
                }
                firefoxOptions.addArguments("--width=1920");
                firefoxOptions.addArguments("--height=1080");
                driver = new FirefoxDriver(firefoxOptions);
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                EdgeOptions edgeOptions = new EdgeOptions();
                if (Boolean.parseBoolean(config.getProperty("selenium.headless", "false"))) {
                    edgeOptions.addArguments("--headless");
                }
                edgeOptions.addArguments("--no-sandbox");
                edgeOptions.addArguments("--disable-dev-shm-usage");
                edgeOptions.addArguments("--window-size=1920,1080");
                driver = new EdgeDriver(edgeOptions);
                break;
                
            default:
                throw new IllegalArgumentException("Browser not supported: " + browserName);
        }
    }
    
    private void configureDriver() {
        // Set implicit wait
        int implicitWait = Integer.parseInt(config.getProperty("selenium.implicit.wait", "10"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        
        // Set page load timeout
        int pageLoadTimeout = Integer.parseInt(config.getProperty("selenium.page.load.timeout", "30"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
        
        // Maximize window if not in headless mode
        if (!Boolean.parseBoolean(config.getProperty("selenium.headless", "false"))) {
            driver.manage().window().maximize();
        }
    }
    
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    protected void navigateToApplication() {
        driver.get(config.getProperty("hospital.app.url"));
    }
}