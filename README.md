# EcommerceHubV7 – Selenium Automation Framework

## Project Overview

EcommerceHubV7 is a Java-based test automation project designed to test key functionality of an e-commerce web application using Selenium WebDriver and TestNG.

The project demonstrates practical software QA automation techniques, including browser-based functional testing, data-driven testing, cross-browser configuration, and automated test reporting.

This project is part of an ongoing QA automation learning and development portfolio.

## Technologies & Tools

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Selenium WebDriver 4.51.0 | Browser automation |
| TestNG 7.12.0 | Test execution and test organization |
| Apache Maven | Dependency management and build automation |
| Apache POI | Excel-based test data support |
| ExtentReports | Test execution reporting |
| Log4j | Logging support |
| Selenium Grid 4.54.0 | Remote browser execution |
| Git & GitHub | Version control and source code management |
| Jenkins | Continuous integration build execution |

## Project Structure

The project is organized using Page Object Model principles, with separate packages for page objects, test cases, base classes, and utilities.

The existing project directory and package structure are maintained.

## Automation Features

### Functional Testing
Automated test classes cover application functionality including login, shopping cart operations, purchase completion, wishlist functionality, and affiliate functionality.

### Data-Driven Testing
Excel-based test data is maintained in:

`testData/EcommerceHubDataSheet.xlsx`

Apache POI is used to support reading test data for data-driven testing.

### Cross-Browser Testing
The TestNG suite contains separate browser test configurations for:
- Google Chrome
- Mozilla Firefox

Safari configuration is currently commented out.

### WebDriver Management
The framework uses ThreadLocal WebDriver management to support separate browser driver instances.

### Automated Test Reporting
ExtentReports is integrated through the TestNG listener.

Reports are generated at:

`reports/ExtentReport.html`

The framework also supports attaching screenshots to failed test results.

## Prerequisites

- Java Development Kit (JDK) 25
- Apache Maven
- Google Chrome and/or Mozilla Firefox
- Selenium Grid when remote browser execution is configured

## Running the Tests

### Maven

From the project root directory:

```bash
mvn clean test
```

Maven cleans the previous build output and executes the TestNG suite configured in `testng.xml`.

### macOS Shell Script

The project includes a shell script for running the Maven test suite:

```bash
chmod +x run.sh
./run.sh
```

## Selenium Grid Configuration

When remote execution is enabled in the project configuration, start Selenium Grid before running the tests:

```bash
java -jar selenium-server-4.54.0.jar standalone
```

The Grid interface is available at:

http://localhost:4444/ui/

Keep the Grid process running while tests execute.

## Maven Configuration

The `pom.xml` manages project dependencies and test execution.

The project uses the Maven Compiler Plugin configured for Java 25 and Maven Surefire Plugin configured to execute the TestNG suite through `testng.xml`.

## Jenkins Integration

Jenkins is configured to retrieve the project source code from GitHub and execute the Maven test suite.

The configured build goals are:

```bash
clean test
```

Remote test execution requires Selenium Grid to be running when the project configuration specifies remote execution.

## Test Execution Configuration

The TestNG suite includes Chrome and Firefox test configurations.

Parallel execution is currently disabled. The suite uses a thread-count setting of 2, but does not specify a parallel execution mode.

## Repository

**GitHub:** https://github.com/patrick-flynn-qa/EcommerceHubV7

**Branch:** `main`

---

*This project demonstrates practical QA automation development using Java, Selenium WebDriver, TestNG, Maven, and supporting testing tools.*
