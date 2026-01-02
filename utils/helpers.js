/** Helper utilities for Selenium automation. */

const { By, until } = require("selenium-webdriver");
const config = require("../config");

/**
 * Wait for an element to be present and visible.
 * @param {WebDriver} driver - WebDriver instance
 * @param {By} locator - Element locator
 * @param {number} timeout - Timeout in milliseconds (defaults to config.ELEMENT_TIMEOUT)
 * @returns {Promise<WebElement>} WebElement if found
 */
async function waitForElement(driver, locator, timeout = null) {
  const waitTimeout = timeout || config.ELEMENT_TIMEOUT;
  try {
    const element = await driver.wait(
      until.elementLocated(locator),
      waitTimeout
    );
    await driver.wait(until.elementIsVisible(element), waitTimeout);
    return element;
  } catch (error) {
    throw new Error(`Element not found: ${locator.toString()}`);
  }
}

/**
 * Wait for an element to be clickable.
 * @param {WebDriver} driver - WebDriver instance
 * @param {By} locator - Element locator
 * @param {number} timeout - Timeout in milliseconds (defaults to config.ELEMENT_TIMEOUT)
 * @returns {Promise<WebElement>} WebElement if found and clickable
 */
async function waitForClickable(driver, locator, timeout = null) {
  const waitTimeout = timeout || config.ELEMENT_TIMEOUT;
  try {
    const element = await driver.wait(
      until.elementLocated(locator),
      waitTimeout
    );
    await driver.wait(until.elementIsVisible(element), waitTimeout);
    await driver.wait(until.elementIsEnabled(element), waitTimeout);
    return element;
  } catch (error) {
    throw new Error(`Element not clickable: ${locator.toString()}`);
  }
}

/**
 * Safely find an element with a locator.
 * @param {WebDriver} driver - WebDriver instance
 * @param {By} locator - Locator (result of By.id(), By.xpath(), etc.)
 * @param {*} unused - Unused parameter (kept for backward compatibility)
 * @param {number} timeout - Timeout in milliseconds
 * @returns {Promise<WebElement|null>} WebElement or null
 */
async function findElementSafe(driver, locator, unused = null, timeout = null) {
  try {
    return await waitForElement(driver, locator, timeout);
  } catch (error) {
    return null;
  }
}

module.exports = {
  waitForElement,
  waitForClickable,
  findElementSafe,
};

