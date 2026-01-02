package Login_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_Practice {
	public static void main(String[] args) throws Exception {
		// Setup ChromeDriver using WebDriverManager
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Navigate to login page
		driver.navigate().to("https://ops-bo-sit.mqbc21.com/backofficeV2/login");
		Thread.sleep(2000);
		
		// Find and fill username
		WebElement txtbx_username = driver.findElement(By.id("loginId"));
		txtbx_username.sendKeys("moon");
		
		// Find and fill password
		driver.findElement(By.id("password")).sendKeys("Orion888!");
		
		// Find and click login button
		WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		loginButton.click();
		
		// Wait and verify login
		Thread.sleep(3000);
		System.out.println("Login successful! Current URL: " + driver.getCurrentUrl());
		Thread.sleep(9000);
		
		driver.quit();
	}
}

