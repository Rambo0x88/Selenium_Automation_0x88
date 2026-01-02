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
 * Smart Element Finder that uses intelligent strategies to find elements.
 * Handles dynamic content, iframes, and various page structures.
 */
public class SmartElementFinder {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final int TIMEOUT = 10;
    
    public SmartElementFinder(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
    }
    
    /**
     * Find any visible text input field on the page
     */
    public WebElement findAnyTextInput(int index) {
        // Wait a bit for dynamic content
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Try multiple strategies to find inputs
        try {
            // Strategy 1: Find all inputs and filter
            List<WebElement> allInputs = driver.findElements(By.tagName("input"));
            List<WebElement> visibleInputs = new ArrayList<>();
            
            for (WebElement input : allInputs) {
                try {
                    String type = input.getAttribute("type");
                    if (type == null || type.isEmpty()) {
                        type = "text"; // Default to text if type is not specified
                    }
                    
                    if (!"password".equals(type) && 
                        !"hidden".equals(type) && 
                        !"submit".equals(type) && 
                        !"button".equals(type) && 
                        !"checkbox".equals(type) && 
                        !"radio".equals(type) &&
                        input.isDisplayed() && 
                        input.isEnabled()) {
                        visibleInputs.add(input);
                        ExtentReportManager.logInfo("Found visible input: type=" + type + ", id=" + input.getAttribute("id") + ", name=" + input.getAttribute("name"));
                    }
                } catch (Exception e) {
                    // Skip this element
                    continue;
                }
            }
            
            ExtentReportManager.logInfo("Total visible text inputs found: " + visibleInputs.size());
            
            if (visibleInputs.size() > index) {
                WebElement selectedInput = visibleInputs.get(index);
                ExtentReportManager.logInfo("Selected input at index " + index + " - id=" + selectedInput.getAttribute("id") + ", name=" + selectedInput.getAttribute("name"));
                return selectedInput;
            } else if (visibleInputs.size() > 0) {
                // If we found some inputs but not enough, use the first one
                ExtentReportManager.logInfo("Not enough inputs found, using first available input");
                return visibleInputs.get(0);
            }
        } catch (Exception e) {
            ExtentReportManager.logInfo("Error finding inputs: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Find element using multiple strategies, including fallback to generic selectors
     */
    public WebElement findElementWithFallback(String elementName, By[] specificLocators, int genericInputIndex) {
        ExtentReportManager.logInfo("Looking for " + elementName + " with " + specificLocators.length + " specific locators");
        
        // First try specific locators with shorter timeout
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        for (By locator : specificLocators) {
            try {
                WebElement element = shortWait.until(ExpectedConditions.presenceOfElementLocated(locator));
                if (element != null) {
                    try {
                        if (element.isDisplayed() && element.isEnabled()) {
                            ExtentReportManager.logInfo("Found " + elementName + " using specific locator: " + locator);
                            return element;
                        }
                    } catch (Exception e) {
                        // Element might be stale, continue
                        continue;
                    }
                }
            } catch (Exception e) {
                // Try next locator
                continue;
            }
        }
        
        // Fallback to generic input finder
        ExtentReportManager.logInfo("Specific locators failed for " + elementName + ", trying generic input finder at index " + genericInputIndex);
        WebElement genericInput = findAnyTextInput(genericInputIndex);
        if (genericInput != null) {
            ExtentReportManager.logInfo("Successfully found " + elementName + " using generic input finder at index " + genericInputIndex);
            return genericInput;
        }
        
        ExtentReportManager.logInfo("Generic input finder also failed for " + elementName);
        throw new RuntimeException("Could not find " + elementName + " using any strategy (specific locators or generic input finder)");
    }
    
    /**
     * Wait for page to be ready (no spinner, no loading indicators)
     */
    public void waitForPageReady() {
        try {
            // Wait for document ready state
            wait.until(driver -> {
                try {
                    return ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return document.readyState").equals("complete");
                } catch (Exception e) {
                    return false;
                }
            });
            
            // Wait a bit more for dynamic content
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            // Continue
        }
    }
    
    /**
     * Find button by text content (case insensitive, partial match)
     */
    public WebElement findButtonByText(String... buttonTexts) {
        for (String text : buttonTexts) {
            try {
                // Try case-insensitive match
                String lowerText = text.toLowerCase();
                WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" + lowerText + "')]")
                ));
                if (button != null && button.isDisplayed()) {
                    return button;
                }
            } catch (Exception e) {
                // Try case-sensitive match
                try {
                    WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(), '" + text + "')]")
                    ));
                    if (button != null && button.isDisplayed()) {
                        return button;
                    }
                } catch (Exception e2) {
                    // Try next text
                    continue;
                }
            }
        }
        return null;
    }
}

