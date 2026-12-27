# Student Management UI Automation

UI automation for the Student Management System using Java 17, Maven,
Cucumber/Gherkin, Selenium WebDriver, and JUnit Platform.

## Prerequisites

- The Student Management application is running at `http://localhost:4200`.
- Its backend and PostgreSQL test database are available.
- Google Chrome is installed. Selenium Manager resolves the browser driver.

The creation scenario submits a synthetic student with a unique email address.
The test record is not deleted automatically and remains in the configured test
database.

## Run

From this repository root:

```powershell
mvn test -Dheadless=true
```

For another frontend URL:

```powershell
mvn test -Dheadless=true -DbaseUrl=http://localhost:4200
```

The Cucumber HTML report is written to `target/cucumber-report.html`.

## Story coverage

`@STUA4-1 @STUA4-7` covers Jira Story STUA4-1 and its System Test Automation
subtask STUA4-7: submitting valid student details, receiving success feedback,
refreshing the list, and seeing the created student in the table.
