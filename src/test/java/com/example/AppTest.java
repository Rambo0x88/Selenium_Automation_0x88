package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Basic Selenium test that opens a browser, navigates to example.com, and
 * verifies the heading text.
 */
public class AppTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        // Selenium Manager (built into Selenium 4.6+) resolves the ChromeDriver binary automatically.
        driver = new ChromeDriver();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void shouldOpenExampleDotCom() {
        driver.get("https://example.com");

        WebElement heading = driver.findElement(By.cssSelector("h1"));
        assertEquals("Example Domain", heading.getText());
    }
}
