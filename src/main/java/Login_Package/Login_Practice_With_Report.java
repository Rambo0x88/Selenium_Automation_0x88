package Login_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Login_Practice_With_Report {
	public static void main(String[] args) throws Exception {
		// Setup report
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter("test-results/Login_Report_" + timeStamp + ".html");
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		ExtentTest test = extent.createTest("Login Test", "Test login functionality");
		
		WebDriver driver = null;
		
		try {
			// Setup ChromeDriver using WebDriverManager
			test.log(Status.INFO, "Setting up ChromeDriver");
			WebDriverManager.chromedriver().setup();
			
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			test.log(Status.INFO, "Chrome browser opened and maximized");
			
			// Navigate to login page
			test.log(Status.INFO, "Navigating to login page");
			driver.navigate().to("https://ops-bo-sit.mqbc21.com/backofficeV2/login");
			Thread.sleep(2000);
			test.log(Status.PASS, "Successfully navigated to login page");
			
			// Find and fill username
			test.log(Status.INFO, "Entering username");
			WebElement txtbx_username = driver.findElement(By.id("loginId"));
			txtbx_username.sendKeys("moon");
			test.log(Status.PASS, "Username entered successfully");
			
			// Find and fill password
			test.log(Status.INFO, "Entering password");
			driver.findElement(By.id("password")).sendKeys("Orion888!");
			test.log(Status.PASS, "Password entered successfully");
			
			// Find and click login button
			test.log(Status.INFO, "Clicking login button");
			WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
			loginButton.click();
			
			// Wait and verify login
			Thread.sleep(3000);
			String currentUrl = driver.getCurrentUrl();
			System.out.println("Login successful! Current URL: " + currentUrl);
			
			if (currentUrl.contains("dashboard")) {
				test.log(Status.PASS, "Login successful! Redirected to: " + currentUrl);
			} else {
				test.log(Status.FAIL, "Login may have failed. Current URL: " + currentUrl);
			}
			
			Thread.sleep(2000);
			
		} catch (Exception e) {
			test.log(Status.FAIL, "Test failed with exception: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (driver != null) {
				driver.quit();
				test.log(Status.INFO, "Browser closed");
			}
			extent.flush();
			System.out.println("Report generated successfully!");
		}
	}
}

