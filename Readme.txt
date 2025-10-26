# DemoBlaze Automation Framework

## Overview
This automation framework is designed to perform **end-to-end testing** for the [DemoBlaze](https://www.demoblaze.com) application. It supports both **UI automation** using Selenium WebDriver and **API automation** using RestAssured. The framework is built with **TestNG** and follows the **Page Object Model (POM)** design pattern for maintainability and scalability.

---

## Key Features
- **Hybrid Automation:** Supports UI and API tests in the same framework.
- **Page Object Model (POM):** Encapsulates UI elements and actions.
- **Reusable Utilities:** Includes screenshot utility for debugging and reporting.
- **Reporting:** Integrated with **ExtentReports** for detailed test reports.
- **TestNG Integration:** Supports test grouping, parallel execution, and custom listeners.
- **Maven Build:** Dependency and build management is handled by Maven.

---

## Project Structure
demoblaze-automation/
│
├─ apiTests/ # API automation tests
│ ├─ CreateUserTest.java # POST API test to create a user
│ └─ GetProductsTest.java # GET API test to fetch products
│
├─ framework/
│ ├─ base/
│ │ └─ BaseTest.java # Base class for all UI tests (WebDriver setup, teardown, ExtentReports)
│ │
│ ├─ pages/ # Page Object Model classes
│ │ ├─ HomePage.java # Represents homepage interactions
│ │ ├─ LoginPage.java # Represents login modal interactions
│ │ └─ CartPage.java # Represents cart page interactions
│ │
│ ├─ utils/
│ │ └─ ScreenshotUtil.java # Utility to take timestamped screenshots
│ │
│ └─ Listener/
│ └─ ExtentTestNGListener.java # TestNG listener for reporting
│
├─ uiTests/ # UI automation tests
│ ├─ AddToCartTest.java # Verifies adding product to cart
│ ├─ LoginTest.java # Verifies login modal
│ └─ PlaceOrderTest.java # Verifies Place Order button in cart
│
├─ pom.xml # Maven configuration & dependencies
├─ testng.xml # TestNG suite file
└─ README.md # Project documentation


---

## Detailed Explanation of Structure

### 1. Page Object Model (`framework.pages`)
- Each web page or component is represented by a separate class.
- **Benefits:**
  - Separates **UI locators and actions** from test logic.
  - Makes tests **readable and maintainable**.
  - Centralized updates: only POM classes need changes if UI changes.

**Example Classes:**
- `HomePage.java` – homepage actions like `clickLogin()` and `goToCart()`.
- `LoginPage.java` – login modal interactions.
- `CartPage.java` – cart page actions like checking visibility of `Place Order` button.

---

### 2. Base Class (`framework.base.BaseTest`)
- Provides **setup and teardown** for WebDriver.
- Integrates **ExtentReports**.
- Opens the application in a **maximized browser** with implicit waits.

**Benefits:**
- Avoids repetitive code in UI test classes.
- Ensures a **consistent test environment**.

---

### 3. Utilities (`framework.utils`)
- `ScreenshotUtil.java` – Captures timestamped screenshots for debugging or reporting.

**Benefits:**
- Centralized screenshot handling.
- Can be integrated with listeners for automatic capture on test failures.

---

### 4. Listeners (`framework.Listener`)
- `ExtentTestNGListener.java` – Custom TestNG listener for ExtentReports integration.
- Logs test start, pass, fail, skip.
- Flushes reports after test suite execution.

**Benefits:**
- Provides **professional HTML reporting**.
- Automatically tracks all test results without modifying individual tests.

---

### 5. UI Tests (`uiTests`)
- Tests are modular and readable, using POM classes.
- Examples:
  - `LoginTest` – Verifies login modal opens.
  - `AddToCartTest` – Adds a product to the cart and verifies.
  - `PlaceOrderTest` – Checks visibility of "Place Order" button.

**Benefits:**
- Focuses on **test behavior**, not element details.
- Easy to **extend with additional UI tests**.

---

### 6. API Tests (`apiTests`)
- Uses **RestAssured** for API testing.
- Examples:
  - `GetProductsTest` – GET request to verify products API.
  - `CreateUserTest` – POST request to create a user.

**Benefits:**
- Keeps **UI and API tests separate** but under the same framework.
- Supports **full-stack testing**.

---

### 7. Maven & TestNG
- `pom.xml` manages dependencies and builds.
- `testng.xml` defines test suites and integrates listeners.

**Benefits:**
- **Maven** provides dependency management and build lifecycle.
- **TestNG suite** allows grouping, ordering, and parallel execution.

---

## Control Flow
**UI Test Flow:**
1. Test class extends `BaseTest`.
2. WebDriver is initialized, browser opened.
3. Test interacts with POM classes.
4. Assertions verify results.
5. Listener logs results in **ExtentReports**.
6. WebDriver closes, report flushed.

**API Test Flow:**
1. Test sends request using RestAssured.
2. Response is validated via assertions.
3. Listener logs results in **ExtentReports**.

---

## Future Enhancements
| Feature | Implementation | Benefits |
|---------|----------------|---------|
| Data-driven testing | `@DataProvider`, Excel, JSON, CSV | Run tests with multiple data sets |
| Parallel execution | Configure `parallel="tests"` or `"methods"` in TestNG | Faster test execution |
| Cross-browser testing | Use `WebDriverFactory` for Chrome, Firefox, Edge | Increased coverage |
| PageFactory | Use `@FindBy` instead of `driver.findElement` | Cleaner POM code |
| Retry logic | Implement `IRetryAnalyzer` | Automatically retry flaky tests |
| CI/CD integration | Jenkins/GitHub Actions pipelines | Continuous automation and reporting |
| Enhanced reporting | Attach screenshots, API logs to ExtentReports | Easier debugging |
| Logging | Integrate `log4j` or `slf4j` | Better traceability and monitoring |
| API validation | JSON schema checks, response validation | More robust API tests |

---

## Best Practices Followed
- **Page Object Model** for maintainable UI tests.
- **Separation of concerns** between UI, API, utils, and test classes.
- **Reusable utilities** for screenshots.
- **Listener-based reporting** with ExtentReports.
- **Hybrid testing framework** combining UI & API.

---

## Getting Started
1. Clone the repository:
   ```bash
   git clone <repo-url>

Navigate to project directory:

cd demoblaze-automation


Run all tests:

mvn clean test


View reports:

ExtentReports: extent-report.html generated in project root.

Screenshots saved in screenshots/ folder.

Conclusion

This framework is designed for scalability, maintainability, and hybrid testing. It provides a solid foundation to:

Add more UI tests.

Expand API coverage.

Integrate with CI/CD pipelines.

Implement advanced features like data-driven testing, cross-browser testing, and enhanced reporting.