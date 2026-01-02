/** Configuration settings for Selenium tests. */

module.exports = {
  // Browser settings
  BROWSER: "chrome", // Options: "chrome", "firefox", "edge"
  HEADLESS: false, // Set to true to run browser in headless mode
  IMPLICIT_WAIT: 10000, // Implicit wait time in milliseconds

  // Test URLs
  BASE_URL: "https://www.google.com",

  // Screenshot settings
  SCREENSHOT_ON_FAILURE: true,
  SCREENSHOT_DIR: "screenshots",

  // Timeout settings
  PAGE_LOAD_TIMEOUT: 30000,
  ELEMENT_TIMEOUT: 10000,
};

