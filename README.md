# 🚀 Project Antigravity - QA Automation Framework

Welcome to the automated testing repository for **Project Antigravity** (MRF Car Rental). This framework is designed to automate the manual UI test cases using modern web-automation standards.

This project utilizes the **Page Object Model (POM)** design pattern to keep test logic and UI elements strictly separated, ensuring high maintainability and code reusability. 

## 🛠️ Tech Stack
* **Language:** Java 11+
* **Build Tool:** Apache Maven
* **Core Automation:** Selenium WebDriver (v4.33.0)
* **Testing Framework:** TestNG (v7.9.0)

*(Note: Selenium 4's built-in **Selenium Manager** is utilized, meaning no external `WebDriverManager` dependencies or manual `chromedriver.exe` setups are required!)*

---

## 📂 Framework Architecture
```text
qa-automation/
├── pom.xml                 # Maven dependencies and project config
└── src/test/java/
    ├── base/
    │   └── BaseTest.java   # WebDriver initialization & Teardown (@BeforeMethod / @AfterMethod)
    ├── pages/
    │   └── LoginPage.java  # Page Object classes containing @FindBy locators and page actions
    └── tests/
        └── LoginTest.java  # TestNG classes containing @Test methods and @DataProviders
