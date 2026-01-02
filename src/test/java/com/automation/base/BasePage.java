package com.automation.base;

import com.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

/**
 * Base page class that provides common functionality for all page objects.
 * Implements Page Factory pattern for element initialization.
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WaitUtils waitUtils;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        // Initialize PageFactory with AjaxElementLocatorFactory for better handling of dynamic elements
        PageFactory.initElements(new AjaxElementLocatorFactory(driver, 10), this);
    }
    
    /**
     * Navigate to a URL
     */
    protected void navigateTo(String url) {
        driver.get(url);
    }
    
    /**
     * Get current page title
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Get current page URL
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Click on an element with wait
     */
    protected void click(WebElement element, String elementName) {
        waitUtils.waitForElementToBeClickable(element);
        element.click();
    }
    
    /**
     * Send keys to an element with wait
     */
    protected void sendKeys(WebElement element, String text, String elementName) {
        waitUtils.waitForElementToBeVisible(element);
        element.clear();
        element.sendKeys(text);
    }
    
    /**
     * Get text from an element
     */
    protected String getText(WebElement element) {
        waitUtils.waitForElementToBeVisible(element);
        return element.getText();
    }
    
    /**
     * Check if element is displayed
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            waitUtils.waitForElementToBeVisible(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

