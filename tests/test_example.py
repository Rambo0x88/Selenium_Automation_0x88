"""Example Selenium test cases."""

import pytest
import sys
import os

# Add parent directory to path to import utils
sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))

from utils.driver_factory import get_driver
import config


class TestExample:
    """Example test class demonstrating Selenium usage."""
    
    @pytest.fixture(scope="function")
    def driver(self):
        """Fixture to create and tear down WebDriver instance."""
        driver = get_driver()
        yield driver
        driver.quit()
    
    def test_google_search(self, driver):
        """Example test: Search on Google."""
        # Navigate to Google
        driver.get(config.BASE_URL)
        
        # Find search box and enter query
        search_box = driver.find_element("name", "q")
        search_box.send_keys("Selenium WebDriver")
        search_box.submit()
        
        # Wait for results and verify page title
        assert "Selenium WebDriver" in driver.title or "Selenium" in driver.title
    
    def test_page_title(self, driver):
        """Example test: Verify page title."""
        driver.get(config.BASE_URL)
        assert "Google" in driver.title
    
    def test_page_load(self, driver):
        """Example test: Verify page loads successfully."""
        driver.get(config.BASE_URL)
        # Verify page loaded by checking if search box is present
        search_box = driver.find_element("name", "q")
        assert search_box.is_displayed()

