package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ElementFinder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Report Page Object class.
 * Contains all elements and actions related to report generation.
 */
public class ReportPage extends BasePage {
    
    private ElementFinder elementFinder;
    
    public ReportPage(WebDriver driver) {
        super(driver);
        this.elementFinder = new ElementFinder(driver);
    }
    
    /**
     * Click report button to generate report
     */
    public void clickReportButton() {
        WebElement reportBtn = findReportButton();
        if (reportBtn != null) {
            click(reportBtn, "Report button");
        } else {
            throw new RuntimeException("Report button not found on the page");
        }
    }
    
    /**
     * Click download button to download report
     */
    public void clickDownloadButton() {
        WebElement downloadBtn = findDownloadButton();
        if (downloadBtn != null) {
            click(downloadBtn, "Download button");
        }
    }
    
    /**
     * Generate and download report
     */
    public void generateAndDownloadReport() {
        clickReportButton();
        // Wait a bit for report to generate
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        clickDownloadButton();
    }
    
    /**
     * Find report button with multiple strategies
     */
    private WebElement findReportButton() {
        return elementFinder.tryFindElement("Report button",
            By.xpath("//button[contains(text(), 'Report') or contains(text(), 'Generate Report')]"),
            By.xpath("//a[contains(text(), 'Report') or contains(text(), 'Generate')]"),
            By.id("report"),
            By.id("generateReport"),
            By.xpath("//span[contains(text(), 'Report')]/parent::button"),
            By.xpath("//span[contains(text(), 'Report')]/parent::a"),
            By.xpath("//button[contains(@class, 'report')]"),
            By.xpath("//a[contains(@class, 'report')]")
        );
    }
    
    /**
     * Find download button with multiple strategies
     */
    private WebElement findDownloadButton() {
        return elementFinder.tryFindElement("Download button",
            By.xpath("//button[contains(text(), 'Download') or contains(text(), 'Export')]"),
            By.xpath("//a[contains(text(), 'Download') or contains(text(), 'Export')]"),
            By.id("download"),
            By.id("export"),
            By.xpath("//button[contains(@class, 'download') or contains(@class, 'export')]"),
            By.xpath("//a[contains(@class, 'download') or contains(@class, 'export')]")
        );
    }
}

