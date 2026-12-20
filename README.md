# Selenium Web Automation Project

## Project Description

This project automates selected features of **The Internet** practice website using Java, Selenium WebDriver, JUnit 5, and Maven.

Website: https://the-internet.herokuapp.com/

## Technologies Used

- Java 17
- Selenium WebDriver 4.27.0
- JUnit 5
- Apache Maven
- Eclipse IDE
- Git and GitHub
- Google Chrome

## Tested Features and Test Classes

The project contains **16 Selenium test methods** across four test classes:

| Feature | Test Class | Number of Tests |
|---|---|---:|
| JavaScript Alerts | `AlertTests` | 4 |
| Checkboxes and Dropdown | `CheckboxDropdownTests` | 4 |
| File Upload | `FileUploadTests` | 4 |
| Login | `LoginTests` | 4 |
| **Total** | | **16** |

## Project Structure

The JUnit test classes are located under:

`src/test/java/Tests/`

The Maven configuration is defined in `pom.xml`.

## Prerequisites

Before running the tests, install:

- Java JDK 17
- Apache Maven
- Google Chrome
- An IDE such as Eclipse (optional)

Make sure Java and Maven are available in your system PATH. Selenium 4.27.0 uses Selenium Manager to help manage the browser driver.

## How to Run the Tests

### 1. Clone the repository

```bash
git clone https://github.com/kharam2026-bit/Selenium-Web-Automation.git
```

### 2. Open the project directory

```bash
cd Selenium-Web-Automation
```

### 3. Run the full test suite

```bash
mvn clean test
```

## Recorded Test Results

The supplied Maven Surefire reports record:

- Total tests: **16**
- Failures: **0**
- Errors: **0**
- Skipped: **0**
- Build status: **SUCCESS**

These results describe the uploaded test execution evidence. Run `mvn clean test` again on the final integrated `main` branch before submission.

## Team Members and Feature Allocation

The team members are:

- El Hussein Mohamed
- Khaled Ramadan
- Hazem Taha
- Khaled Ahmed

The individual feature allocation, each member's branch, commits, and Pull Request should be added here after confirmation by the team.

## GitHub Repository

https://github.com/kharam2026-bit/Selenium-Web-Automation

## Notes Before Submission

- Confirm the required team size with the instructor.
- Document each member's assigned feature and individual contribution.
- Add links/evidence for Pull Requests, teammate reviews, and merges where applicable.
- Verify that the final integrated `main` branch passes `mvn clean test`.

