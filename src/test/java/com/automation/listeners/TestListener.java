package com.automation.listeners;

import com.automation.reports.ExtentReportManager;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for test execution events.
 * Integrates with ExtentReports for comprehensive test reporting.
 */
public class TestListener implements ITestListener {
    
    @Override
    public void onStart(ITestContext context) {
        ExtentReportManager.initReports();
    }
    
    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flushReports();
    }
    
    @Override
    public void onTestStart(ITestResult result) {
        // Test start is handled in BaseTest
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        // Test success is handled in BaseTest
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        // Test failure is handled in BaseTest
    }
    
    @Override
    public void onTestSkipped(ITestResult result) {
        // Test skip is handled in BaseTest
    }
    
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not implemented
    }
}

