package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.config.ConfigReader;
import com.automation.utils.ElementFinder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Login Page Object class.
 * Contains all elements and actions related to the login page.
 */
public class LoginPage extends BasePage {
    
    private ElementFinder elementFinder;
    
    public LoginPage(WebDriver driver) {
        super(driver);
        this.elementFinder = new ElementFinder(driver);
    }
    
    /**
     * Navigate to login page
     */
    public void navigateToLoginPage() {
        navigateTo(ConfigReader.getProperty("login.url"));
    }
    
    /**
     * Enter username
     */
    public void enterUsername(String username) {
        WebElement usernameElement = findUsernameField();
        sendKeys(usernameElement, username, "Username field");
    }
    
    /**
     * Enter password
     */
    public void enterPassword(String password) {
        WebElement passwordElement = findPasswordField();
        sendKeys(passwordElement, password, "Password field");
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        WebElement loginBtn = findLoginButton();
        if (loginBtn != null) {
            click(loginBtn, "Login button");
        } else {
            // Try pressing Enter on password field as fallback
            WebElement passwordField = findPasswordField();
            passwordField.sendKeys(org.openqa.selenium.Keys.RETURN);
        }
    }
    
    /**
     * Perform login action
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Find username field with multiple strategies
     */
    private WebElement findUsernameField() {
        return elementFinder.findElement("Username field",
            By.id("username"),
            By.name("username"),
            By.id("user"),
            By.name("user"),
            By.id("email"),
            By.name("email"),
            By.id("login"),
            By.xpath("//input[@type='text']"),
            By.xpath("//input[@type='email']"),
            By.xpath("//input[contains(@placeholder, 'username') or contains(@placeholder, 'user') or contains(@placeholder, 'email')]"),
            By.xpath("//input[contains(@class, 'username') or contains(@class, 'user') or contains(@class, 'email')]"),
            By.xpath("//input[contains(@id, 'user') or contains(@id, 'email')]"),
            By.xpath("//input[contains(@name, 'user') or contains(@name, 'email')]"),
            By.cssSelector("input[type='text']"),
            By.cssSelector("input[type='email']")
        );
    }
    
    /**
     * Find password field with multiple strategies
     */
    private WebElement findPasswordField() {
        return elementFinder.findElement("Password field",
            By.id("password"),
            By.name("password"),
            By.id("pass"),
            By.name("pass"),
            By.id("pwd"),
            By.name("pwd"),
            By.xpath("//input[@type='password']"),
            By.xpath("//input[contains(@placeholder, 'password') or contains(@placeholder, 'pass')]"),
            By.xpath("//input[contains(@class, 'password') or contains(@class, 'pass')]"),
            By.xpath("//input[contains(@id, 'pass') or contains(@id, 'pwd')]"),
            By.xpath("//input[contains(@name, 'pass') or contains(@name, 'pwd')]"),
            By.cssSelector("input[type='password']")
        );
    }
    
    /**
     * Find login button with multiple strategies
     */
    private WebElement findLoginButton() {
        WebElement button = elementFinder.tryFindElement("Login button",
            By.xpath("//button[contains(text(), 'Login') or contains(text(), 'Sign in') or contains(text(), 'Log in')]"),
            By.xpath("//button[contains(@class, 'login') or contains(@class, 'signin')]"),
            By.xpath("//input[@type='submit']"),
            By.id("login"),
            By.id("submit"),
            By.name("login"),
            By.name("submit"),
            By.cssSelector("button[type='submit']"),
            By.cssSelector("input[type='submit']"),
            By.xpath("//button[@type='submit']"),
            By.xpath("//a[contains(text(), 'Login') or contains(text(), 'Sign in')]"),
            By.xpath("//*[contains(@onclick, 'login') or contains(@onclick, 'submit')]")
        );
        return button;
    }
}

