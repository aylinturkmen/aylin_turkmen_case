package org.insider.utils;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.logging.Level;
import java.util.logging.Logger;

@Log4j2
public class DriverManager {

    private static final ThreadLocal<WebDriver> THREAD_LOCAL_DRIVER = new ThreadLocal<>();

    static {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
    }

    private DriverManager() {}

    public static WebDriver getWebDriver() {
        if (THREAD_LOCAL_DRIVER.get() == null) {
            String browserType = ConfigManager.getProperty("browser").toLowerCase();
            WebDriver driver;
            switch (browserType) {
                case "firefox" -> {
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    firefoxOptions.addArguments("--width=1920", "--height=1080");
                    driver = new FirefoxDriver(firefoxOptions);
                }
                case "edge" -> {
                    EdgeOptions edgeOptions = new EdgeOptions();
                    edgeOptions.addArguments("--start-maximized", "--ignore-certificate-errors");
                    driver = new EdgeDriver(edgeOptions);
                }
                default -> {
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--start-maximized", "--ignore-certificate-errors");
                    driver = new ChromeDriver(chromeOptions);
                }
            }
            THREAD_LOCAL_DRIVER.set(driver);
        }
        return THREAD_LOCAL_DRIVER.get();
    }

    public static void closeDriver() {
        WebDriver driver = THREAD_LOCAL_DRIVER.get();
        if (driver != null) {
            driver.quit();
            THREAD_LOCAL_DRIVER.remove();
        }
    }

}