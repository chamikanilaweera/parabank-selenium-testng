# ParaBank UI Automation (Selenium + TestNG)

UI test automation for the [ParaBank](https://parabank.parasoft.com/parabank/index.htm) demo banking site.

## Tech stack
Java 17+, Selenium WebDriver 4, TestNG, Maven, Page Object Model

## Test scenarios
1. Register a new user
2. Log out and log in
3. Open a new savings account
4. Transfer funds
5. Pay a bill
6. View accounts overview

## Run
Requires JDK 17+, Maven and Google Chrome.

    mvn clean test
    mvn clean test -Dheadless=true

Reports: `target/surefire-reports/`
