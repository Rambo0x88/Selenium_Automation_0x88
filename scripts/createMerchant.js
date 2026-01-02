/** Automation script for creating merchant and generating report. */

const { By, Key } = require("selenium-webdriver");
const { getDriver } = require("../utils/driverFactory");
const { findElementSafe } = require("../utils/helpers");

class MerchantAutomation {
  constructor() {
    this.loginUrl = "https://ops-bo-sit.mqbc21.com/backofficeV2/merchant";
    this.username = "david";
    this.password = "1234567890a@A78";
    this.merchantName = "Merchant 01";
    this.domain = "https://ops-bo-sit.mqbc21.com";
    this.driver = null;
  }

  async login() {
    console.log(`Navigating to: ${this.loginUrl}`);
    await this.driver.get(this.loginUrl);
    await this.driver.sleep(2000); // Wait for page to load

    // Try multiple common login field selectors
    const usernameSelectors = [
      By.id("username"),
      By.name("username"),
      By.id("user"),
      By.name("user"),
      By.id("email"),
      By.name("email"),
      By.id("login"),
      By.xpath("//input[@type='text' or @type='email']"),
      By.xpath("//input[contains(@placeholder, 'username') or contains(@placeholder, 'user') or contains(@placeholder, 'email')]"),
    ];

    const passwordSelectors = [
      By.id("password"),
      By.name("password"),
      By.id("pass"),
      By.name("pass"),
      By.xpath("//input[@type='password']"),
    ];

    const loginButtonSelectors = [
      By.xpath("//button[contains(text(), 'Login') or contains(text(), 'Sign in') or contains(text(), 'Log in')]"),
      By.xpath("//input[@type='submit']"),
      By.id("login"),
      By.id("submit"),
      By.name("login"),
      By.css("button[type='submit']"),
      By.css("input[type='submit']"),
    ];

    // Find username field
    let usernameField = null;
    for (const locator of usernameSelectors) {
      usernameField = await findElementSafe(this.driver, locator, null, 3000);
      if (usernameField) {
        console.log(`Found username field using: ${locator.toString()}`);
        break;
      }
    }

    if (!usernameField) {
      throw new Error(
        "Could not find username field. Please check the page structure."
      );
    }

    // Find password field
    let passwordField = null;
    for (const locator of passwordSelectors) {
      passwordField = await findElementSafe(this.driver, locator, null, 3000);
      if (passwordField) {
        console.log(`Found password field using: ${locator.toString()}`);
        break;
      }
    }

    if (!passwordField) {
      throw new Error(
        "Could not find password field. Please check the page structure."
      );
    }

    // Enter credentials
    console.log(`Entering username: ${this.username}`);
    await usernameField.clear();
    await usernameField.sendKeys(this.username);
    await this.driver.sleep(500);

    console.log(`Entering password: ${"*".repeat(this.password.length)}`);
    await passwordField.clear();
    await passwordField.sendKeys(this.password);
    await this.driver.sleep(500);

    // Find and click login button
    let loginButton = null;
    for (const locator of loginButtonSelectors) {
      loginButton = await findElementSafe(this.driver, locator, null, 3000);
      if (loginButton) {
        console.log(`Found login button using: ${locator.toString()}`);
        break;
      }
    }

    if (!loginButton) {
      // Try pressing Enter as fallback
      console.log("Login button not found, trying Enter key...");
      await passwordField.sendKeys(Key.RETURN);
    } else {
      await loginButton.click();
    }

    // Wait for page to load after login
    console.log("Waiting for login to complete...");
    await this.driver.sleep(3000);

    // Check if login was successful (you may need to adjust this check)
    const currentUrl = await this.driver.getCurrentUrl();
    const pageSource = await this.driver.getPageSource();
    if (
      currentUrl.toLowerCase().includes("login") &&
      pageSource.toLowerCase().includes("error")
    ) {
      throw new Error("Login failed. Please check credentials.");
    }

    console.log("Login successful!");
  }

  async createMerchant() {
    console.log("\n=== Creating Merchant ===");

    // Try to find "Create" or "Add" button
    const createButtonSelectors = [
      By.xpath("//button[contains(text(), 'Create') or contains(text(), 'Add') or contains(text(), 'New Merchant')]"),
      By.xpath("//a[contains(text(), 'Create') or contains(text(), 'Add')]"),
      By.id("create"),
      By.id("add"),
      By.css("button.btn-primary"),
      By.css("a.btn-primary"),
    ];

    let createButton = null;
    for (const locator of createButtonSelectors) {
      createButton = await findElementSafe(this.driver, locator, null, 5000);
      if (createButton) {
        console.log(`Found create button using: ${locator.toString()}`);
        await createButton.click();
        await this.driver.sleep(2000);
        break;
      }
    }

    if (!createButton) {
      console.log(
        "Create button not found. Assuming we're already on merchant creation page."
      );
    }

    // Fill merchant name
    const merchantNameSelectors = [
      By.id("merchantName"),
      By.name("merchantName"),
      By.id("name"),
      By.name("name"),
      By.id("merchant_name"),
      By.name("merchant_name"),
      By.xpath("//input[contains(@placeholder, 'Merchant') or contains(@placeholder, 'Name')]"),
      By.xpath("//label[contains(text(), 'Merchant') or contains(text(), 'Name')]/following::input[1]"),
    ];

    let merchantNameField = null;
    for (const locator of merchantNameSelectors) {
      merchantNameField = await findElementSafe(this.driver, locator, null, 5000);
      if (merchantNameField) {
        console.log(`Found merchant name field using: ${locator.toString()}`);
        break;
      }
    }

    if (merchantNameField) {
      console.log(`Entering merchant name: ${this.merchantName}`);
      await merchantNameField.clear();
      await merchantNameField.sendKeys(this.merchantName);
      await this.driver.sleep(500);
    } else {
      console.log(
        "Warning: Merchant name field not found. Please fill manually."
      );
    }

    // Fill domain
    const domainSelectors = [
      By.id("domain"),
      By.name("domain"),
      By.id("merchantDomain"),
      By.name("merchantDomain"),
      By.id("url"),
      By.name("url"),
      By.xpath("//input[contains(@placeholder, 'Domain') or contains(@placeholder, 'URL')]"),
      By.xpath("//label[contains(text(), 'Domain') or contains(text(), 'URL')]/following::input[1]"),
    ];

    let domainField = null;
    for (const locator of domainSelectors) {
      domainField = await findElementSafe(this.driver, locator, null, 5000);
      if (domainField) {
        console.log(`Found domain field using: ${locator.toString()}`);
        break;
      }
    }

    if (domainField) {
      console.log(`Entering domain: ${this.domain}`);
      await domainField.clear();
      await domainField.sendKeys(this.domain);
      await this.driver.sleep(500);
    } else {
      console.log("Warning: Domain field not found. Please fill manually.");
    }

    // Submit the form
    const submitButtonSelectors = [
      By.xpath("//button[contains(text(), 'Save') or contains(text(), 'Submit') or contains(text(), 'Create')]"),
      By.xpath("//button[@type='submit']"),
      By.id("submit"),
      By.id("save"),
      By.css("button[type='submit']"),
    ];

    let submitButton = null;
    for (const locator of submitButtonSelectors) {
      submitButton = await findElementSafe(this.driver, locator, null, 5000);
      if (submitButton) {
        console.log(`Found submit button using: ${locator.toString()}`);
        break;
      }
    }

    if (submitButton) {
      console.log("Submitting merchant creation form...");
      await submitButton.click();
      await this.driver.sleep(3000);
      console.log("Merchant creation submitted!");
    } else {
      console.log("Warning: Submit button not found. Please submit manually.");
      // Try pressing Enter as fallback
      if (domainField) {
        await domainField.sendKeys(Key.RETURN);
      }
    }
  }

  async generateReport() {
    console.log("\n=== Generating Report ===");

    // Wait a bit for merchant to be created
    await this.driver.sleep(2000);

    // Try to find report generation button/menu
    const reportSelectors = [
      By.xpath("//button[contains(text(), 'Report') or contains(text(), 'Generate Report')]"),
      By.xpath("//a[contains(text(), 'Report') or contains(text(), 'Generate')]"),
      By.id("report"),
      By.id("generateReport"),
      By.xpath("//span[contains(text(), 'Report')]/parent::button"),
      By.xpath("//span[contains(text(), 'Report')]/parent::a"),
    ];

    let reportButton = null;
    for (const locator of reportSelectors) {
      reportButton = await findElementSafe(this.driver, locator, null, 5000);
      if (reportButton) {
        console.log(`Found report button using: ${locator.toString()}`);
        break;
      }
    }

    if (reportButton) {
      await reportButton.click();
      await this.driver.sleep(2000);
      console.log("Report generation initiated!");

      // Look for download/export button if report opens in modal or new page
      const downloadButton = await findElementSafe(
        this.driver,
        By.xpath("//button[contains(text(), 'Download') or contains(text(), 'Export')]"),
        null,
        3000
      );
      if (downloadButton) {
        await downloadButton.click();
        console.log("Report download initiated!");
      }
    } else {
      console.log(
        "Warning: Report button not found. Please generate report manually."
      );
    }
  }

  async run() {
    try {
      this.driver = await getDriver();
      await this.login();
      await this.createMerchant();
      await this.generateReport();
      console.log("\n=== Automation Completed ===");
      console.log("Waiting 10 seconds before closing browser...");
      await this.driver.sleep(10000);
    } catch (error) {
      console.error(`\nError occurred: ${error.message}`);
      console.log("Taking screenshot...");
      try {
        const fs = require("fs");
        const image = await this.driver.takeScreenshot();
        const buffer = Buffer.from(image, "base64");
        fs.writeFileSync("error_screenshot.png", buffer);
        console.log("Screenshot saved as error_screenshot.png");
      } catch (screenshotError) {
        console.error("Could not save screenshot:", screenshotError.message);
      }
      throw error;
    } finally {
      if (this.driver) {
        await this.driver.quit();
      }
    }
  }
}

// Main function to run the automation
async function main() {
  const automation = new MerchantAutomation();
  await automation.run();
}

// Run if executed directly
if (require.main === module) {
  main().catch((error) => {
    console.error("Automation failed:", error);
    process.exit(1);
  });
}

module.exports = MerchantAutomation;

