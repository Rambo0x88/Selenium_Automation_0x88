package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ElementFinder;
import com.automation.utils.SmartElementFinder;
import com.automation.reports.ExtentReportManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Merchant Page Object class.
 * Contains all elements and actions related to merchant creation and management.
 */
public class MerchantPage extends BasePage {
    
    private ElementFinder elementFinder;
    private SmartElementFinder smartFinder;
    
    public MerchantPage(WebDriver driver) {
        super(driver);
        this.elementFinder = new ElementFinder(driver);
        this.smartFinder = new SmartElementFinder(driver);
    }
    
    /**
     * Click create merchant button
     */
    public void clickCreateButton() {
        ExtentReportManager.logInfo("Looking for Create/Add button...");
        WebElement createBtn = findCreateButton();
        if (createBtn != null) {
            ExtentReportManager.logInfo("Found create button, clicking...");
            click(createBtn, "Create button");
            // Wait for form/modal to appear
            smartFinder.waitForPageReady();
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } else {
            ExtentReportManager.logInfo("Create button not found, assuming form is already visible");
        }
    }
    
    /**
     * Enter merchant name
     */
    public void enterMerchantName(String merchantName) {
        ExtentReportManager.logInfo("Looking for merchant name field...");
        WebElement nameFieldElement = findMerchantNameField();
        ExtentReportManager.logInfo("Found merchant name field, entering: " + merchantName);
        sendKeys(nameFieldElement, merchantName, "Merchant name field");
    }
    
    /**
     * Enter domain
     */
    public void enterDomain(String domain) {
        ExtentReportManager.logInfo("Looking for domain field...");
        WebElement domainElement = findDomainField();
        ExtentReportManager.logInfo("Found domain field, entering: " + domain);
        sendKeys(domainElement, domain, "Domain field");
    }
    
    /**
     * Click submit button to save merchant
     */
    public void clickSubmitButton() {
        WebElement submitBtn = findSubmitButton();
        if (submitBtn != null) {
            click(submitBtn, "Submit button");
        } else {
            // Try pressing Enter as fallback
            WebElement domainField = findDomainField();
            domainField.sendKeys(org.openqa.selenium.Keys.RETURN);
        }
    }
    
    /**
     * Create a new merchant
     */
    public void createMerchant(String merchantName, String domain) {
        // Wait for page to be ready
        smartFinder.waitForPageReady();
        
        clickCreateButton();
        
        // Wait again after clicking create
        smartFinder.waitForPageReady();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        enterMerchantName(merchantName);
        
        // Small delay between fields
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        enterDomain(domain);
        
        // Wait before submitting
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        clickSubmitButton();
    }
    
    /**
     * Find create button with multiple strategies
     */
    private WebElement findCreateButton() {
        // Try smart finder first (better text matching)
        WebElement button = smartFinder.findButtonByText("create", "add", "new");
        if (button != null) {
            return button;
        }
        
        // Fallback to elementFinder
        return elementFinder.tryFindElement("Create button",
            By.xpath("//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create')]"),
            By.xpath("//button[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]"),
            By.xpath("//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'create')]"),
            By.xpath("//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]"),
            By.xpath("//button[contains(text(), 'Create') or contains(text(), 'Add') or contains(text(), 'New')]"),
            By.xpath("//a[contains(text(), 'Create') or contains(text(), 'Add')]"),
            By.id("create"),
            By.id("add"),
            By.cssSelector("button.btn-primary"),
            By.cssSelector("a.btn-primary"),
            By.xpath("//button[contains(@class, 'create') or contains(@class, 'add')]"),
            By.xpath("//*[@role='button' and (contains(text(), 'Create') or contains(text(), 'Add'))]")
        );
    }
    
    /**
     * Find merchant name field with multiple strategies including smart fallback
     */
    private WebElement findMerchantNameField() {
        By[] specificLocators = {
            By.id("merchantName"),
            By.name("merchantName"),
            By.id("name"),
            By.name("name"),
            By.id("merchant_name"),
            By.name("merchant_name"),
            By.xpath("//input[contains(@placeholder, 'Merchant') or contains(@placeholder, 'Name')]"),
            By.xpath("//label[contains(text(), 'Merchant') or contains(text(), 'Name')]/following::input[1]"),
            By.xpath("//input[contains(@id, 'merchant') or contains(@id, 'name')]"),
            By.xpath("//input[contains(@name, 'merchant') or contains(@name, 'name')]")
        };
        
        try {
            return smartFinder.findElementWithFallback("Merchant name field", specificLocators, 0);
        } catch (Exception e) {
            ExtentReportManager.logInfo("Smart finder failed: " + e.getMessage());
            // Try generic input finder directly before giving up
            ExtentReportManager.logInfo("Attempting direct generic input finder...");
            WebElement genericInput = smartFinder.findAnyTextInput(0);
            if (genericInput != null) {
                ExtentReportManager.logInfo("Successfully found generic input for merchant name field");
                return genericInput;
            }
            // Last resort: throw the exception
            throw new RuntimeException("Could not find merchant name field using any strategy: " + e.getMessage(), e);
        }
    }
    
    /**
     * Find domain field with multiple strategies including smart fallback
     */
    private WebElement findDomainField() {
        By[] specificLocators = {
            By.id("domain"),
            By.name("domain"),
            By.id("merchantDomain"),
            By.name("merchantDomain"),
            By.id("url"),
            By.name("url"),
            By.xpath("//input[contains(@placeholder, 'Domain') or contains(@placeholder, 'URL')]"),
            By.xpath("//label[contains(text(), 'Domain') or contains(text(), 'URL')]/following::input[1]"),
            By.xpath("//input[contains(@id, 'domain') or contains(@id, 'url')]"),
            By.xpath("//input[contains(@name, 'domain') or contains(@name, 'url')]")
        };
        
        try {
            return smartFinder.findElementWithFallback("Domain field", specificLocators, 1);
        } catch (Exception e) {
            ExtentReportManager.logInfo("Smart finder failed: " + e.getMessage());
            // Try generic input finder directly before giving up
            ExtentReportManager.logInfo("Attempting direct generic input finder for domain field...");
            WebElement genericInput = smartFinder.findAnyTextInput(1);
            if (genericInput != null) {
                ExtentReportManager.logInfo("Successfully found generic input for domain field");
                return genericInput;
            }
            // Last resort: throw the exception
            throw new RuntimeException("Could not find domain field using any strategy: " + e.getMessage(), e);
        }
    }
    
    /**
     * Find submit button with multiple strategies
     */
    private WebElement findSubmitButton() {
        return elementFinder.tryFindElement("Submit button",
            By.xpath("//button[contains(text(), 'Save') or contains(text(), 'Submit') or contains(text(), 'Create')]"),
            By.xpath("//button[@type='submit']"),
            By.id("submit"),
            By.id("save"),
            By.cssSelector("button[type='submit']"),
            By.xpath("//button[contains(@class, 'submit') or contains(@class, 'save')]")
        );
    }
}

