package com.hybrid.framework.pages;

import com.hybrid.framework.base.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        PageFactory.initElements(driver, this);
    }

    // Navigation method that any page class or test can use
    public void navigateTo(String url) {
        driver.get(url);
    }

    // (Optional) Getter if you need the driver reference for advanced operations,
    // but it's rarely needed outside the framework internals.
    public WebDriver getDriver() {
        return driver;
    }
}