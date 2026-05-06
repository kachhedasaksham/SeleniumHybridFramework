package com.hybrid.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GoogleHomePage extends BasePage {

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    public void enterSearchTerm(String term) {
        searchBox.sendKeys(term);
    }

    public void clickSearch() {
        searchButton.submit(); // using submit to avoid "Google Search" button issues
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}