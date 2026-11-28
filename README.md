# ParaBank UI Test Automation (Individual Project)

UI test automation for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking site.

- Automated 6 test cases for ParaBank (registration, logout/login, account opening, fund transfer, bill payment, accounts overview) using Selenium WebDriver and TestNG.
- Used the Page Object Model with explicit waits for AJAX-loaded content.
- Controlled the end-to-end flow with TestNG priorities, method dependencies and assertions.

**Technologies:** Java, Selenium WebDriver, TestNG, Maven, Page Object Model (POM), Git, GitHub

## Test results
6 of 6 tests passed.

![Test results](test-results.png)

## How to run
Requires JDK 17+, Maven and Google Chrome.

```bash
cd parabank-selenium-testng
mvn clean test
```
