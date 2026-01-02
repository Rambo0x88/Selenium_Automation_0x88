"""Helper utilities for Selenium automation."""

from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException
import config


def wait_for_element(driver, locator, timeout=None):
    """
    Wait for an element to be present and visible.
    
    Args:
        driver: WebDriver instance
        locator: Tuple of (By, value) for element locator
        timeout: Timeout in seconds (defaults to config.ELEMENT_TIMEOUT)
    
    Returns:
        WebElement if found
    """
    if timeout is None:
        timeout = config.ELEMENT_TIMEOUT
    
    try:
        element = WebDriverWait(driver, timeout).until(
            EC.presence_of_element_located(locator)
        )
        return element
    except TimeoutException:
        raise TimeoutException(f"Element not found: {locator}")


def wait_for_clickable(driver, locator, timeout=None):
    """
    Wait for an element to be clickable.
    
    Args:
        driver: WebDriver instance
        locator: Tuple of (By, value) for element locator
        timeout: Timeout in seconds (defaults to config.ELEMENT_TIMEOUT)
    
    Returns:
        WebElement if found and clickable
    """
    if timeout is None:
        timeout = config.ELEMENT_TIMEOUT
    
    try:
        element = WebDriverWait(driver, timeout).until(
            EC.element_to_be_clickable(locator)
        )
        return element
    except TimeoutException:
        raise TimeoutException(f"Element not clickable: {locator}")


def find_element_safe(driver, by, value, timeout=None):
    """
    Safely find an element with multiple selector strategies.
    
    Args:
        driver: WebDriver instance
        by: By strategy (By.ID, By.NAME, By.XPATH, etc.)
        value: Selector value
        timeout: Timeout in seconds
    
    Returns:
        WebElement or None
    """
    try:
        return wait_for_element(driver, (by, value), timeout)
    except TimeoutException:
        return None

