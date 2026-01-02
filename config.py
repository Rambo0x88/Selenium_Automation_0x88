"""Configuration settings for Selenium tests."""

# Browser settings
BROWSER = "chrome"  # Options: "chrome", "firefox", "edge"
HEADLESS = False  # Set to True to run browser in headless mode
IMPLICIT_WAIT = 10  # Implicit wait time in seconds

# Test URLs
BASE_URL = "https://www.google.com"

# Screenshot settings
SCREENSHOT_ON_FAILURE = True
SCREENSHOT_DIR = "screenshots"

# Timeout settings
PAGE_LOAD_TIMEOUT = 30
ELEMENT_TIMEOUT = 10

