package com.hybrid.framework.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

    // ThreadLocal ensures each parallel test thread gets its own driver instance
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private DriverManager() {} // private constructor to prevent instantiation

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            WebDriverManager.chromedriver().setup();
            driver.set(new ChromeDriver());
            driver.get().manage().window().maximize();
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();   // essential for ThreadLocal cleanup
        }
    }

}
