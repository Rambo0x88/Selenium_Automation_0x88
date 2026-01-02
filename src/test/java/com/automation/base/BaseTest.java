package com.automation.base;

import com.automation.config.ConfigReader;
import com.automation.reports.ExtentReportManager;
import com.automation.utils.DriverManager;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

/**
 * Base test class that provides common setup and teardown methods for all tests.
 * Implements the Page Object Model pattern foundation.
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected ExtentTest test;
    
    @BeforeSuite
    public void beforeSuite() {
        ExtentReportManager.initReports();
        ConfigReader.loadProperties();
    }
    
    @BeforeMethod
    public void setUp(Method method) {
        String testName = method.getName();
        test = ExtentReportManager.createTest(testName);
        
        // Initialize driver based on configuration
        driver = DriverManager.getDriver();
        test.info("Browser: " + ConfigReader.getProperty("browser"));
        test.info("Test started: " + testName);
    }
    
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            ExtentReportManager.logFail("Test failed: " + result.getThrowable().getMessage());
            ExtentReportManager.addScreenshot(driver, "Failure Screenshot");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.logPass("Test passed successfully");
        } else {
            ExtentReportManager.logSkip("Test was skipped");
        }
        
        DriverManager.quitDriver();
        ExtentReportManager.flushReports();
    }
    
    @AfterSuite
    public void afterSuite() {
        ExtentReportManager.flushReports();
    }
}

