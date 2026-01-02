"""Automation script for creating merchant and generating report."""

import sys
import os
import time
from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
from selenium.common.exceptions import TimeoutException, NoSuchElementException

# Add parent directory to path to import utils
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from utils.driver_factory import get_driver
from utils.helpers import wait_for_element, wait_for_clickable, find_element_safe
import config


class MerchantAutomation:
    """Automation class for merchant creation and report generation."""
    
    def __init__(self):
        """Initialize the automation with driver and credentials."""
        self.driver = get_driver()
        self.login_url = "https://ops-bo-sit.mqbc21.com/backofficeV2/merchant"
        self.username = "david"
        self.password = "1234567890a@A78"
        self.merchant_name = "Merchant 01"
        self.domain = "https://ops-bo-sit.mqbc21.com"
    
    def login(self):
        """Login to the backoffice system."""
        print(f"Navigating to: {self.login_url}")
        self.driver.get(self.login_url)
        time.sleep(2)  # Wait for page to load
        
        # Try multiple common login field selectors
        username_selectors = [
            (By.ID, "username"),
            (By.NAME, "username"),
            (By.ID, "user"),
            (By.NAME, "user"),
            (By.ID, "email"),
            (By.NAME, "email"),
            (By.ID, "login"),
            (By.XPATH, "//input[@type='text' or @type='email']"),
            (By.XPATH, "//input[contains(@placeholder, 'username') or contains(@placeholder, 'user') or contains(@placeholder, 'email')]"),
        ]
        
        password_selectors = [
            (By.ID, "password"),
            (By.NAME, "password"),
            (By.ID, "pass"),
            (By.NAME, "pass"),
            (By.XPATH, "//input[@type='password']"),
        ]
        
        login_button_selectors = [
            (By.XPATH, "//button[contains(text(), 'Login') or contains(text(), 'Sign in') or contains(text(), 'Log in')]"),
            (By.XPATH, "//input[@type='submit']"),
            (By.ID, "login"),
            (By.ID, "submit"),
            (By.NAME, "login"),
            (By.CSS_SELECTOR, "button[type='submit']"),
            (By.CSS_SELECTOR, "input[type='submit']"),
        ]
        
        # Find username field
        username_field = None
        for by, value in username_selectors:
            username_field = find_element_safe(self.driver, by, value, timeout=3)
            if username_field:
                print(f"Found username field using: {by}={value}")
                break
        
        if not username_field:
            raise Exception("Could not find username field. Please check the page structure.")
        
        # Find password field
        password_field = None
        for by, value in password_selectors:
            password_field = find_element_safe(self.driver, by, value, timeout=3)
            if password_field:
                print(f"Found password field using: {by}={value}")
                break
        
        if not password_field:
            raise Exception("Could not find password field. Please check the page structure.")
        
        # Enter credentials
        print(f"Entering username: {self.username}")
        username_field.clear()
        username_field.send_keys(self.username)
        time.sleep(0.5)
        
        print(f"Entering password: {'*' * len(self.password)}")
        password_field.clear()
        password_field.send_keys(self.password)
        time.sleep(0.5)
        
        # Find and click login button
        login_button = None
        for by, value in login_button_selectors:
            login_button = find_element_safe(self.driver, by, value, timeout=3)
            if login_button:
                print(f"Found login button using: {by}={value}")
                break
        
        if not login_button:
            # Try pressing Enter as fallback
            print("Login button not found, trying Enter key...")
            password_field.send_keys(Keys.RETURN)
        else:
            login_button.click()
        
        # Wait for page to load after login
        print("Waiting for login to complete...")
        time.sleep(3)
        
        # Check if login was successful (you may need to adjust this check)
        if "login" in self.driver.current_url.lower() and "error" in self.driver.page_source.lower():
            raise Exception("Login failed. Please check credentials.")
        
        print("Login successful!")
    
    def create_merchant(self):
        """Create a new merchant."""
        print("\n=== Creating Merchant ===")
        
        # Try to find "Create" or "Add" button
        create_button_selectors = [
            (By.XPATH, "//button[contains(text(), 'Create') or contains(text(), 'Add') or contains(text(), 'New Merchant')]"),
            (By.XPATH, "//a[contains(text(), 'Create') or contains(text(), 'Add')]"),
            (By.ID, "create"),
            (By.ID, "add"),
            (By.CSS_SELECTOR, "button.btn-primary"),
            (By.CSS_SELECTOR, "a.btn-primary"),
        ]
        
        create_button = None
        for by, value in create_button_selectors:
            create_button = find_element_safe(self.driver, by, value, timeout=5)
            if create_button:
                print(f"Found create button using: {by}={value}")
                create_button.click()
                time.sleep(2)
                break
        
        if not create_button:
            print("Create button not found. Assuming we're already on merchant creation page.")
        
        # Fill merchant name
        merchant_name_selectors = [
            (By.ID, "merchantName"),
            (By.NAME, "merchantName"),
            (By.ID, "name"),
            (By.NAME, "name"),
            (By.ID, "merchant_name"),
            (By.NAME, "merchant_name"),
            (By.XPATH, "//input[contains(@placeholder, 'Merchant') or contains(@placeholder, 'Name')]"),
            (By.XPATH, "//label[contains(text(), 'Merchant') or contains(text(), 'Name')]/following::input[1]"),
        ]
        
        merchant_name_field = None
        for by, value in merchant_name_selectors:
            merchant_name_field = find_element_safe(self.driver, by, value, timeout=5)
            if merchant_name_field:
                print(f"Found merchant name field using: {by}={value}")
                break
        
        if merchant_name_field:
            print(f"Entering merchant name: {self.merchant_name}")
            merchant_name_field.clear()
            merchant_name_field.send_keys(self.merchant_name)
            time.sleep(0.5)
        else:
            print("Warning: Merchant name field not found. Please fill manually.")
        
        # Fill domain
        domain_selectors = [
            (By.ID, "domain"),
            (By.NAME, "domain"),
            (By.ID, "merchantDomain"),
            (By.NAME, "merchantDomain"),
            (By.ID, "url"),
            (By.NAME, "url"),
            (By.XPATH, "//input[contains(@placeholder, 'Domain') or contains(@placeholder, 'URL')]"),
            (By.XPATH, "//label[contains(text(), 'Domain') or contains(text(), 'URL')]/following::input[1]"),
        ]
        
        domain_field = None
        for by, value in domain_selectors:
            domain_field = find_element_safe(self.driver, by, value, timeout=5)
            if domain_field:
                print(f"Found domain field using: {by}={value}")
                break
        
        if domain_field:
            print(f"Entering domain: {self.domain}")
            domain_field.clear()
            domain_field.send_keys(self.domain)
            time.sleep(0.5)
        else:
            print("Warning: Domain field not found. Please fill manually.")
        
        # Submit the form
        submit_button_selectors = [
            (By.XPATH, "//button[contains(text(), 'Save') or contains(text(), 'Submit') or contains(text(), 'Create')]"),
            (By.XPATH, "//button[@type='submit']"),
            (By.ID, "submit"),
            (By.ID, "save"),
            (By.CSS_SELECTOR, "button[type='submit']"),
        ]
        
        submit_button = None
        for by, value in submit_button_selectors:
            submit_button = find_element_safe(self.driver, by, value, timeout=5)
            if submit_button:
                print(f"Found submit button using: {by}={value}")
                break
        
        if submit_button:
            print("Submitting merchant creation form...")
            submit_button.click()
            time.sleep(3)
            print("Merchant creation submitted!")
        else:
            print("Warning: Submit button not found. Please submit manually.")
            # Try pressing Enter as fallback
            if domain_field:
                domain_field.send_keys(Keys.RETURN)
    
    def generate_report(self):
        """Generate a report."""
        print("\n=== Generating Report ===")
        
        # Wait a bit for merchant to be created
        time.sleep(2)
        
        # Try to find report generation button/menu
        report_selectors = [
            (By.XPATH, "//button[contains(text(), 'Report') or contains(text(), 'Generate Report')]"),
            (By.XPATH, "//a[contains(text(), 'Report') or contains(text(), 'Generate')]"),
            (By.ID, "report"),
            (By.ID, "generateReport"),
            (By.XPATH, "//span[contains(text(), 'Report')]/parent::button"),
            (By.XPATH, "//span[contains(text(), 'Report')]/parent::a"),
        ]
        
        report_button = None
        for by, value in report_selectors:
            report_button = find_element_safe(self.driver, by, value, timeout=5)
            if report_button:
                print(f"Found report button using: {by}={value}")
                break
        
        if report_button:
            report_button.click()
            time.sleep(2)
            print("Report generation initiated!")
            
            # Look for download/export button if report opens in modal or new page
            download_selectors = [
                (By.XPATH, "//button[contains(text(), 'Download') or contains(text(), 'Export')]"),
                (By.XPATH, "//a[contains(text(), 'Download') or contains(text(), 'Export')]"),
                (By.ID, "download"),
                (By.ID, "export"),
            ]
            
            download_button = find_element_safe(self.driver, By.XPATH, "//button[contains(text(), 'Download') or contains(text(), 'Export')]", timeout=3)
            if download_button:
                download_button.click()
                print("Report download initiated!")
        else:
            print("Warning: Report button not found. Please generate report manually.")
    
    def run(self):
        """Run the complete automation workflow."""
        try:
            self.login()
            self.create_merchant()
            self.generate_report()
            print("\n=== Automation Completed ===")
            print("Waiting 10 seconds before closing browser...")
            time.sleep(10)
        except Exception as e:
            print(f"\nError occurred: {str(e)}")
            print("Taking screenshot...")
            try:
                self.driver.save_screenshot("error_screenshot.png")
                print("Screenshot saved as error_screenshot.png")
            except:
                pass
            raise
        finally:
            self.driver.quit()


def main():
    """Main function to run the automation."""
    automation = MerchantAutomation()
    automation.run()


if __name__ == "__main__":
    main()

