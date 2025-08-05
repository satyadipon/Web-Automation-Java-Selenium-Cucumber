# Web Automation Java Selenium Cucumber

A comprehensive Maven-based BDD web automation framework using Java, Selenium WebDriver, and Cucumber for testing the OrangeHRM demo application.

## Project Structure

```
Web-Automation-Java-Selenium-Cucumber/
├── src/
│   ├── main/java/com/automation/
│   │   ├── pages/
│   │   │   ├── BasePage.java          # Base page with common operations
│   │   │   ├── LoginPage.java         # Login page object
│   │   │   └── DashboardPage.java     # Dashboard page object
│   │   └── utils/
│   │       ├── ConfigManager.java     # Configuration management
│   │       ├── BrowserManager.java    # WebDriver instance management
│   │       ├── AssertUtil.java        # Custom assertion utilities
│   │       └── ScreenshotUtil.java    # Screenshot utility
│   └── test/
│       ├── java/com/automation/
│       │   ├── stepdefinitions/
│       │   │   ├── LoginStepDefinitions.java    # Login feature step definitions
│       │   │   ├── DashboardStepDefinitions.java # Dashboard feature step definitions
│       │   │   └── Hooks.java                   # Cucumber hooks for setup/teardown
│       │   └── runners/
│       │       └── CucumberTestRunner.java      # TestNG Cucumber runner
│       └── resources/
│           ├── features/
│           │   ├── login.feature                # Login BDD scenarios
│           │   └── dashboard.feature            # Dashboard BDD scenarios
│           ├── config.properties                # Environment and credentials config
│           ├── extent.properties               # Extent report configuration
│           ├── extent-config.xml               # Extent report theme config
│           └── testng.xml                      # TestNG suite configuration
├── test-output/                               # Test reports and screenshots
├── pom.xml                                   # Maven configuration
└── README.md                                 # Project documentation
```

## Features

- **BDD with Cucumber**: Behavior-driven development using Gherkin language
- **Maven-based Project**: Easy dependency management and build process
- **Selenium WebDriver**: Industry-standard web automation framework
- **WebDriverManager**: Automatic driver management for Chrome, Firefox, and Edge
- **Page Object Model (PageFactory)**: Well-structured and maintainable test code
- **TestNG Integration**: Powerful testing framework with Cucumber
- **Environment Configuration**: Properties-based configuration for different environments
- **Extent Reports**: Rich HTML test reports with Cucumber integration
- **Screenshot on Failure**: Automatic screenshot capture on test failures
- **Multi-browser Support**: Chrome, Firefox, and Edge support
- **Tag-based Execution**: Run specific scenarios using Cucumber tags

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- Chrome, Firefox, or Edge browser

## BDD Features

### Login Feature (`login.feature`)
- **Successful login with valid credentials** - Verify user can login with correct username/password
- **Failed login scenarios** - Test various invalid credential combinations
- **Boundary testing** - Test login with different credential combinations using Scenario Outline

### Dashboard Feature (`dashboard.feature`)
- **Dashboard verification** - Verify dashboard elements after successful login
- **Navigation testing** - Test navigation within the dashboard
- **Logout functionality** - Verify user can logout and return to login page

## Cucumber Tags

- `@smoke` - Critical test scenarios
- `@regression` - Full regression test scenarios  
- `@positive` - Positive test scenarios
- `@negative` - Negative test scenarios
- `@boundary` - Boundary value testing

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Web-Automation-Java-Selenium-Cucumber
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Update configuration if needed**
   Edit `src/test/resources/config.properties` for different environments or credentials

4. **Run all tests**
   ```bash
   mvn test
   ```

5. **Run specific tags**
   ```bash
   mvn test -Dcucumber.filter.tags="@smoke"
   mvn test -Dcucumber.filter.tags="@regression"
   mvn test -Dcucumber.filter.tags="@positive and @smoke"
   ```

6. **Run specific feature**
   ```bash
   mvn test -Dcucumber.options="src/test/resources/features/login.feature"
   ```

## Configuration

### Environment Settings (`config.properties`)
- Multiple environment support (dev, staging, prod)
- Browser selection (chrome, firefox, edge)
- Headless mode configuration
- Timeout settings
- Test credentials

### Browser Configuration
- **Chrome**: Default browser with ChromeOptions configuration
- **Firefox**: Firefox with FirefoxOptions
- **Edge**: Microsoft Edge with EdgeOptions
- **Headless Mode**: Available for all browsers

## Reporting

### Extent Reports
- **Location**: `test-output/extent-report.html`
- **Features**: Rich HTML reports with BDD scenarios, steps, and screenshots
- **Integration**: Seamless Cucumber integration with step-by-step reporting

### Cucumber Reports
- **HTML Reports**: `target/cucumber-reports/`
- **JSON Reports**: `target/cucumber-reports/Cucumber.json`
- **XML Reports**: `target/cucumber-reports/Cucumber.xml`

### Screenshots
- **Location**: `test-output/screenshots/`
- **Trigger**: Automatic capture on test failures
- **Format**: PNG with timestamp
- **Integration**: Embedded in Cucumber reports

## Key Differences from Traditional Selenium Project

1. **BDD Approach**: Uses Gherkin language for test scenarios
2. **Cucumber Integration**: Step definitions map Gherkin steps to automation code
3. **Behavior-Driven**: Tests are written from user behavior perspective
4. **Natural Language**: Test scenarios are readable by non-technical stakeholders
5. **Tag-based Execution**: Flexible test execution using Cucumber tags
6. **Living Documentation**: Feature files serve as living documentation

## Project Benefits

- **Business Readable**: Gherkin scenarios are easily understood by business stakeholders
- **Maintainability**: Clear separation between test logic and scenarios
- **Reusability**: Step definitions can be reused across multiple scenarios
- **Traceability**: Direct mapping between requirements and test scenarios
- **Collaboration**: Enables collaboration between technical and non-technical team members

## Running Tests

### Command Line Options

```bash
# Run all tests
mvn test

# Run smoke tests only
mvn test -Dcucumber.filter.tags="@smoke"

# Run regression tests
mvn test -Dcucumber.filter.tags="@regression"

# Run tests in headless mode
mvn test -Dheadless=true

# Run with specific browser
mvn test -Dbrowser=firefox

# Generate reports only (dry run)
mvn test -Dcucumber.options="--dry-run"
```

## Dependencies

- **Selenium WebDriver**: 4.15.0
- **WebDriverManager**: 5.6.2
- **Cucumber Java**: 7.18.0
- **Cucumber TestNG**: 7.18.0
- **TestNG**: 7.8.0
- **Extent Reports**: 5.0.9
- **Extent Cucumber Adapter**: 1.14.0
- **Apache Commons IO**: 2.11.0

## Contributing

1. Follow the existing BDD structure and conventions
2. Write clear and descriptive Gherkin scenarios
3. Implement step definitions following the established patterns
4. Add appropriate tags to new scenarios
5. Include test scenarios for new features
6. Update this README for significant changes

## Troubleshooting

### Common Issues

1. **WebDriver Issues**: WebDriverManager automatically downloads drivers
2. **Port Conflicts**: Chrome runs on port 9222, ensure it's available
3. **Screenshot Failures**: Check write permissions for test-output directory
4. **Configuration Errors**: Verify config.properties file exists and is properly formatted

### Browser-specific Issues

- **Chrome**: Ensure latest Chrome browser is installed
- **Firefox**: May require GeckoDriver path configuration
- **Edge**: Requires Microsoft Edge browser installation

## Best Practices

1. **Scenario Writing**: Keep scenarios focused and independent
2. **Step Definitions**: Write reusable and atomic step definitions
3. **Page Objects**: Maintain clean page object structure
4. **Data Management**: Use scenario context for data sharing between steps
5. **Error Handling**: Implement proper error handling and logging
6. **Tags**: Use meaningful tags for test organization and execution
