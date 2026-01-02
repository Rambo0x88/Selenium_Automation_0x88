# Selenium Java Automation Framework

A robust Selenium WebDriver automation framework built with Java, following industry best practices and design patterns.

## Framework Features

- ✅ **Page Object Model (POM)** - Clean separation of page objects and test logic
- ✅ **Page Factory** - Element initialization using annotations
- ✅ **TestNG** - Advanced test execution and reporting
- ✅ **ExtentReports** - Beautiful HTML test reports
- ✅ **WebDriverManager** - Automatic browser driver management
- ✅ **Configuration Management** - Properties-based configuration
- ✅ **Logging** - Log4j2 for comprehensive logging
- ✅ **Screenshot on Failure** - Automatic screenshot capture
- ✅ **ThreadLocal** - Support for parallel test execution
- ✅ **Wait Utilities** - Custom wait utilities for better synchronization
- ✅ **Base Classes** - Reusable base classes for tests and pages

## Project Structure

```
selenium-framework/
├── pom.xml                          # Maven configuration
├── testng.xml                       # TestNG suite configuration
├── README.md                        # Project documentation
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automation/
│       │           ├── base/        # Base classes
│       │           │   ├── BaseTest.java
│       │           │   └── BasePage.java
│       │           ├── config/      # Configuration
│       │           │   └── ConfigReader.java
│       │           ├── listeners/   # TestNG listeners
│       │           │   └── TestListener.java
│       │           ├── pages/       # Page Object classes
│       │           │   ├── LoginPage.java
│       │           │   ├── MerchantPage.java
│       │           │   └── ReportPage.java
│       │           ├── reports/     # Reporting
│       │           │   └── ExtentReportManager.java
│       │           ├── tests/       # Test classes
│       │           │   └── MerchantCreationTest.java
│       │           └── utils/       # Utility classes
│       │               ├── DriverManager.java
│       │               └── WaitUtils.java
│       └── resources/
│           ├── config.properties    # Configuration file
│           └── log4j2.xml          # Logging configuration
│
└── test-output/                     # Generated reports and logs
    ├── reports/
    ├── screenshots/
    └── logs/
```

## Prerequisites

- **Java 11 or higher** - [Download Java](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6+** - [Download Maven](https://maven.apache.org/download.cgi)
- **IDE** (Eclipse, IntelliJ IDEA, or VS Code)

## Setup Instructions

### 1. Clone or Download the Project

```bash
cd /path/to/workspace
```

### 2. Build the Project

```bash
mvn clean install
```

This will:
- Download all Maven dependencies
- Compile the Java code
- Run the tests (if configured)

### 3. Configure Properties

Edit `src/test/resources/config.properties` to customize:

```properties
# Browser Configuration
browser=chrome              # chrome, firefox, edge
headless=false             # true for headless mode

# Application URLs
base.url=https://ops-bo-sit.mqbc21.com
login.url=https://ops-bo-sit.mqbc21.com/backofficeV2/merchant

# Credentials
username=david
password=1234567890a@A78

# Merchant Details
merchant.name=Merchant 01
merchant.domain=https://ops-bo-sit.mqbc21.com

# Timeout Settings (in seconds)
implicit.wait=10
explicit.wait=15
page.load.timeout=30
```

## Running Tests

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=MerchantCreationTest
```

### Run Tests with TestNG XML

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run from IDE

1. Right-click on `testng.xml` → Run As → TestNG Suite
2. Or right-click on test class → Run As → TestNG Test

## Test Execution Flow

The framework executes the following workflow:

1. **Setup** (`BaseTest.setUp()`)
   - Initialize ExtentReports
   - Create WebDriver instance
   - Configure browser settings

2. **Test Execution**
   - Navigate to login page
   - Perform login
   - Create merchant
   - Generate report

3. **Teardown** (`BaseTest.tearDown()`)
   - Capture screenshot on failure
   - Quit WebDriver
   - Generate ExtentReports

## Reports

### ExtentReports

After test execution, open the HTML report:

```
test-output/reports/AutomationTestReport.html
```

The report includes:
- Test execution summary
- Pass/fail status
- Screenshots on failure
- Detailed test steps
- Execution time

### Logs

Logs are available at:
```
test-output/logs/automation.log
```

## Browser Drivers

The framework uses **WebDriverManager** which automatically:
- Downloads the correct browser driver version
- Manages driver binaries
- No manual driver setup required!

Supported browsers:
- Chrome (Chromium)
- Firefox (Gecko)
- Microsoft Edge

## Design Patterns Used

### 1. Page Object Model (POM)
- Separates page logic from test logic
- Each page has its own class with elements and methods
- Easy maintenance and reusability

### 2. Page Factory
- Uses `@FindBy` annotations for element initialization
- Lazy loading with AjaxElementLocatorFactory
- Cleaner and more maintainable code

### 3. Singleton Pattern
- DriverManager uses ThreadLocal for thread safety
- ExtentReportManager for centralized reporting

### 4. Factory Pattern
- DriverManager creates driver instances based on configuration

## Best Practices Implemented

✅ **Separation of Concerns** - Tests, Pages, Utils are separated
✅ **DRY Principle** - Reusable utilities and base classes
✅ **Configuration Management** - Externalized configuration
✅ **Error Handling** - Proper exception handling
✅ **Logging** - Comprehensive logging strategy
✅ **Reporting** - Rich HTML reports with screenshots
✅ **Parallel Execution** - ThreadLocal support for parallel runs
✅ **Wait Strategies** - Explicit waits for better synchronization
✅ **Code Comments** - Well-documented code

## Adding New Tests

1. **Create Page Object** (if needed)
   ```java
   public class NewPage extends BasePage {
       @FindBy(id = "elementId")
       private WebElement element;
       
       public NewPage(WebDriver driver) {
           super(driver);
       }
   }
   ```

2. **Create Test Class**
   ```java
   public class NewTest extends BaseTest {
       @Test
       public void testSomething() {
           // Test logic
       }
   }
   ```

3. **Add to testng.xml** (optional)

## Troubleshooting

### Browser Driver Issues
- WebDriverManager should handle this automatically
- If issues persist, check internet connection for driver downloads

### Element Not Found
- Check if element selectors are correct
- Verify page load timing
- Use explicit waits in page objects

### Reports Not Generated
- Check `test-output/reports/` directory
- Verify ExtentReports dependency in pom.xml

## Contributing

1. Follow the existing code structure
2. Maintain code standards
3. Add proper comments and documentation
4. Write meaningful test descriptions

## License

This project is for educational and automation purposes.

## Support

For issues or questions, please check:
- Test logs in `test-output/logs/`
- Screenshots in `test-output/screenshots/`
- ExtentReports for detailed test execution information
