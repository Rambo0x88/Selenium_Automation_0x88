/** WebDriver factory for creating browser instances. */

const { Builder, Capabilities } = require("selenium-webdriver");
const chrome = require("selenium-webdriver/chrome");
const firefox = require("selenium-webdriver/firefox");
const edge = require("selenium-webdriver/edge");
const config = require("../config");

/**
 * Create and return a WebDriver instance.
 * @param {string} browserName - Browser to use ("chrome", "firefox", "edge"). If null, uses config.BROWSER
 * @returns {Promise<WebDriver>} WebDriver instance
 */
async function getDriver(browserName = null) {
  const browser = browserName ? browserName.toLowerCase() : config.BROWSER.toLowerCase();
  let driver;

  if (browser === "chrome") {
    const options = new chrome.Options();
    if (config.HEADLESS) {
      options.addArguments("--headless");
    }
    options.addArguments("--no-sandbox");
    options.addArguments("--disable-dev-shm-usage");
    driver = await new Builder()
      .forBrowser("chrome")
      .setChromeOptions(options)
      .build();
  } else if (browser === "firefox") {
    const options = new firefox.Options();
    if (config.HEADLESS) {
      options.addArguments("--headless");
    }
    driver = await new Builder()
      .forBrowser("firefox")
      .setFirefoxOptions(options)
      .build();
  } else if (browser === "edge") {
    const options = new edge.Options();
    if (config.HEADLESS) {
      options.addArguments("--headless");
    }
    driver = await new Builder()
      .forBrowser("MicrosoftEdge")
      .setEdgeOptions(options)
      .build();
  } else {
    throw new Error(`Unsupported browser: ${browser}`);
  }

  // Apply common settings
  await driver.manage().setTimeouts({
    implicit: config.IMPLICIT_WAIT,
    pageLoad: config.PAGE_LOAD_TIMEOUT,
  });
  await driver.manage().window().maximize();

  return driver;
}

module.exports = { getDriver };

