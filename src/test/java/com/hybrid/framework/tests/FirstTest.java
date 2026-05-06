package com.hybrid.framework.tests;

import com.hybrid.framework.base.DriverManager;
import com.hybrid.framework.pages.GoogleHomePage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstTest {

    @BeforeMethod
    public void setUp() {
        DriverManager.getDriver();  // initializes driver for this thread
    }

    @Test
    public void searchInGoogle() {
        GoogleHomePage homePage = new GoogleHomePage();
        homePage.navigateTo("https://www.google.com");  // ✅ uses the public method
        homePage.enterSearchTerm("Selenium hybrid framework");
        homePage.clickSearch();
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.contains("Selenium hybrid framework"));
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}