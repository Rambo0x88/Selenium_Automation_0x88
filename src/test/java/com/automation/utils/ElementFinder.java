package com.automation.utils;

import com.automation.reports.ExtentReportManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for flexible element finding with multiple strategies.
 * Tries various locator strategies to find elements dynamically.
 */
public class ElementFinder {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final int TIMEOUT = 5;
    
    public ElementFinder(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }
    
    /**
     * Find element using multiple strategies
     */
    public WebElement findElement(String elementName, By... locators) {
        List<String> triedLocators = new ArrayList<>();
        
        for (By locator : locators) {
            try {
                triedLocators.add(locator.toString());
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (element != null && element.isDisplayed()) {
                    ExtentReportManager.logInfo("Found " + elementName + " using: " + locator);
                    return element;
                }
            } catch (Exception e) {
                // Try next locator
                continue;
            }
        }
        
        // If all locators failed, log error and take screenshot
        String errorMsg = String.format(
            "Could not find '%s' element. Tried locators: %s. Current URL: %s, Page Title: %s",
            elementName, triedLocators, driver.getCurrentUrl(), driver.getTitle()
        );
        
        ExtentReportManager.logFail(errorMsg);
        
        // Take screenshot for debugging
        try {
            String screenshotPath = takeScreenshot(elementName);
            ExtentReportManager.logInfo("Screenshot saved: " + screenshotPath);
        } catch (Exception e) {
            ExtentReportManager.logInfo("Could not take screenshot: " + e.getMessage());
        }
        
        throw new RuntimeException(errorMsg);
    }
    
    /**
     * Find element with timeout
     */
    public WebElement findElementWithTimeout(int timeoutSeconds, String elementName, By... locators) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
        List<String> triedLocators = new ArrayList<>();
        
        for (By locator : locators) {
            try {
                triedLocators.add(locator.toString());
                WebElement element = customWait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (element != null && element.isDisplayed()) {
                    ExtentReportManager.logInfo("Found " + elementName + " using: " + locator);
                    return element;
                }
            } catch (Exception e) {
                continue;
            }
        }
        
        String errorMsg = String.format(
            "Could not find '%s' element after %d seconds. Tried locators: %s",
            elementName, timeoutSeconds, triedLocators
        );
        throw new RuntimeException(errorMsg);
    }
    
    /**
     * Try to find element, return null if not found (non-throwing)
     */
    public WebElement tryFindElement(String elementName, By... locators) {
        for (By locator : locators) {
            try {
                WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (element != null && element.isDisplayed()) {
                    ExtentReportManager.logInfo("Found " + elementName + " using: " + locator);
                    return element;
                }
            } catch (Exception e) {
                continue;
            }
        }
        return null;
    }
    
    /**
     * Take screenshot for debugging
     */
    private String takeScreenshot(String elementName) {
        try {
            String screenshotDir = "test-output/screenshots/";
            java.io.File screenshotDirectory = new java.io.File(screenshotDir);
            if (!screenshotDirectory.exists()) {
                screenshotDirectory.mkdirs();
            }
            
            String screenshotPath = screenshotDir + elementName.replaceAll("\\s+", "_") + "_" + System.currentTimeMillis() + ".png";
            java.io.File screenshot = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            screenshot.renameTo(new java.io.File(screenshotPath));
            
            return screenshotPath;
        } catch (Exception e) {
            return null;
        }
    }
}

