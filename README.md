<p align="center">
  <img src="docs/images/banner.png" alt="Amazon Web Application Automation" width="100%">
</p>

<p align="center">
  <img alt="Java 17" src="https://img.shields.io/badge/Java-17-E76F00?style=flat-square">
  <img alt="Selenium WebDriver 4.38" src="https://img.shields.io/badge/Selenium_WebDriver-4.38-43B02A?style=flat-square">
  <img alt="TestNG 7" src="https://img.shields.io/badge/TestNG-7.x-D9381E?style=flat-square">
  <img alt="Maven" src="https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square">
  <img alt="Pattern: Page Object Model" src="https://img.shields.io/badge/Pattern-Page_Object_Model-0A66C2?style=flat-square">
  <img alt="Tests: 6 of 6 passing" src="https://img.shields.io/badge/Tests-6%2F6_passing-2EA44F?style=flat-square">
</p>

# Amazon Web Application Automation

Automation testing of the **amazon.in** shopping flow, written in **Java** with **Selenium WebDriver** and **TestNG** and structured with the **Page Object Model (POM)**.

## Table of Contents

1. [Executive Summary](#executive-summary)
2. [Test Scenario](#test-scenario)
3. [Technical Architecture](#technical-architecture)
4. [Key Framework Features](#key-framework-features)
5. [Technology Stack](#technology-stack)
6. [Repository Structure](#repository-structure)
7. [Getting Started](#getting-started)
8. [Test Execution Results](#test-execution-results)
9. [Code Snapshots](#code-snapshots)
10. [Known Limitations and Next Steps](#known-limitations-and-next-steps)
11. [Author](#author)
12. [Disclaimer](#disclaimer)

---

## Executive Summary

This project automates a real shopping journey on the Amazon India website: searching for a product, applying a brand filter, opening a product in a new browser tab, adding it to the cart, searching for a second item, opening the cart and clicking **Proceed to Buy**.

The framework is built with **Java**, **Selenium WebDriver** and **TestNG**. It follows the **Page Object Model with PageFactory**, which keeps web element locators and UI actions in one class (`Amazon_PageObject`) and leaves the test class (`Amazon_Test`) reading like the steps a user takes. This separation makes the code easier to read, reuse and maintain.

The suite has **6 prioritised tests** that run in order inside a single Chrome session. In the latest recorded run all **6 tests passed**, with the tests taking **41.4 seconds** in total.

---

## Test Scenario

```mermaid
flowchart LR
    S(["Start Chrome"]) --> T1["1 SearchShoes"] --> T2["2 SubmitSearchShoes"] --> T3["3 NikeCheckbox"] --> T4["4 Scroll"] --> T5["5 GoToShoe1"] --> T6["6 ATC_And_Buy"] --> E(["Quit browser"])
```

| # | Test method | What it does | Page object method |
|:-:|---|---|---|
| 1 | `SearchShoes` | Types **"Nike shoes for man"** into the search box | `Search(String)` |
| 2 | `SubmitSearchShoes` | Clicks the search button | `SubmitSearch()` |
| 3 | `NikeCheckbox` | Scrolls the **Nike** brand filter into view and ticks it | `ClickCheckbox()` |
| 4 | `Scroll` | Scrolls down the results page with the Page Down key | `ScrollDown()` |
| 5 | `GoToShoe1` | Scrolls to the first **Mens Nike Quest** result and opens it (it opens in a new tab) | `Shoe1()` |
| 6 | `ATC_And_Buy` | Switches to the new tab, adds the shoe to the cart, searches **"Laptop"**, selects a laptop, opens the cart and clicks **Proceed to Buy** | `ATC_And_Buy()` |

The tests are sequential on purpose. Each one continues from the page the previous test left open.

---

## Technical Architecture

```mermaid
flowchart TD
    A["testng.xml<br/>TestNG suite"] --> B["Amazon_Test.java<br/>6 prioritised tests"]
    B -->|"calls action methods"| C["Amazon_PageObject.java<br/>locators and UI actions"]
    C -->|"PageFactory and @FindBy"| D["Selenium WebDriver 4"]
    D --> E["Chrome browser"]
    E --> F["amazon.in"]
    B -.->|"produces"| G["TestNG reports<br/>HTML and XML"]
```

---

## Key Framework Features

- **Page Object Model with PageFactory:** web elements are declared once with `@FindBy` XPath locators and wrapped in readable action methods.
- **Prioritised TestNG execution:** `@Test(priority = n)` runs the six tests in a fixed order, with `@BeforeClass` starting the browser and `@AfterClass` closing it.
- **Multi-window handling:** `WebDriverWait` with `ExpectedConditions.numberOfWindowsToBe(2)` waits for the new tab, then the driver switches to it using window handles.
- **Scrolling and keyboard actions:** `JavascriptExecutor` (`scrollIntoView`) brings elements into view, and the Selenium `Actions` class sends Page Down and Page Up key presses.
- **Browser configuration:** `ChromeOptions` sets a desktop user agent and hides the automation info bar.
- **Maven and Surefire:** dependencies and test execution are managed in `pom.xml`, and the suite is defined in `testng.xml`.
- **Built-in reporting:** TestNG produces HTML and XML reports for every run (see `test-output/`).

---

## Technology Stack

| Category | Technology |
|---|---|
| Programming language | Java 17 |
| Automation tool | Selenium WebDriver 4.38 |
| Testing framework | TestNG 7.x |
| Design pattern | Page Object Model (POM) with PageFactory |
| Build tool | Apache Maven (Surefire plugin) |
| Browser | Google Chrome |
| IDE | Eclipse IDE |
| Reports | TestNG HTML and JUnit-style XML reports |

---

## Repository Structure

```text
Amazon-Web-Automation/
├── src/
│   └── test/
│       ├── java/Automation_Project_2/
│       │   ├── Amazon_PageObject.java    # Locators (PageFactory) and UI action methods
│       │   └── Amazon_Test.java          # TestNG class: setup, 6 prioritised tests, teardown
│       └── resources/
│           └── commands.properties       # Base URL and browser values (reference)
├── test-output/                          # TestNG reports from the recorded run (HTML and XML)
├── docs/
│   ├── images/                           # Banner, results summary and code snapshots
│   └── Code-Snapshots.md                 # Rendered snapshots of the source files
├── testng.xml                            # TestNG suite used by Maven Surefire
├── pom.xml                               # Maven dependencies and Surefire configuration
├── .gitignore
└── README.md
```

---

## Getting Started

**Prerequisites**

- JDK 17 or newer
- Apache Maven 3.8 or newer
- Google Chrome (latest version)
- An internet connection

**Run the tests**

```bash
git clone https://github.com/anurag2111singh/Amazon-Web-Automation-Selenium-TestNG.git
cd Amazon-Web-Automation-Selenium-TestNG
mvn clean test
```

Selenium 4 downloads the matching ChromeDriver automatically. A Chrome window opens, runs the six tests in about a minute and closes. When you use Maven, the reports are written to `target/surefire-reports/`.

**Run from Eclipse:** import the project as a Maven project, then right-click `testng.xml` and choose **Run As → TestNG Suite**. TestNG writes its reports to `test-output/`.

---

## Test Execution Results

<p align="center">
  <img src="docs/images/test-execution-summary.png" alt="Test execution summary: 6 of 6 tests passed" width="100%">
</p>

| # | Test | Duration | Result |
|:-:|---|--:|:-:|
| 1 | `SearchShoes` | 1.48 s | ✅ Pass |
| 2 | `SubmitSearchShoes` | 4.52 s | ✅ Pass |
| 3 | `NikeCheckbox` | 2.03 s | ✅ Pass |
| 4 | `Scroll` | 2.18 s | ✅ Pass |
| 5 | `GoToShoe1` | 1.03 s | ✅ Pass |
| 6 | `ATC_And_Buy` | 30.15 s | ✅ Pass |

**Latest recorded run:** 9 Dec 2025, run from Eclipse on Chrome. Total 6, passed 6, failed 0, skipped 0. The six tests took 41.4 s, and starting the browser took a further 10.4 s.

The original TestNG reports are in [`test-output/`](test-output/). Download the repository and open `test-output/emailable-report.html` or `test-output/index.html` in a browser to see them. The raw results are in `test-output/testng-results.xml`.

---

## Code Snapshots

Syntax-highlighted snapshots of the source files are in [docs/Code-Snapshots.md](docs/Code-Snapshots.md). The full code is in [`src/test/java/Automation_Project_2/`](src/test/java/Automation_Project_2/).

---

## Known Limitations and Next Steps

This is a learning project, and these are the improvements I plan to make:

- **Add assertions.** The tests currently drive the flow. Adding `Assert` checks, for example for the search results, the applied filter and the cart contents, would make each test verify an outcome.
- **Replace fixed waits.** `Thread.sleep` pauses the run for a set time. Explicit waits (`WebDriverWait` with `ExpectedConditions`) would make the tests faster and more reliable.
- **Make locators more resilient.** The XPath locators depend on Amazon's current page layout and on the first product in the results, so they may need updating when the site changes.
- **Read settings from `commands.properties`.** The base URL and browser are not yet read from the file, and the Apache POI dependency is ready for data-driven tests with Excel.
- **Extend the coverage.** Add login, logout and checkout scenarios, and richer reporting with ExtentReports (already listed in `pom.xml`).

---

## Author

**Anurag Singh**: Software Testing and QA Automation, Pune, India

- LinkedIn: [linkedin.com/in/anurag2111singh](https://www.linkedin.com/in/anurag2111singh)
- GitHub: [github.com/anurag2111singh](https://github.com/anurag2111singh)

---

## Disclaimer

This project was created for learning and portfolio purposes. It is not affiliated with or endorsed by Amazon. Automated interaction with a live shopping website can be changed or restricted by the site, so please run it responsibly and in line with the website's terms of use.
