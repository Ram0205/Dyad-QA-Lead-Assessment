# Dyad Technologies – QA Automation Practical Assessment
## Scenario 5: Wishlist to Cart Validation (Java + Selenium)

**Application:** https://demowebshop.tricentis.com/

This project automates the complete Scenario 5 workflow from the supplied assignment PDF using Java 17, Selenium 4, TestNG, Maven, Page Object Model (POM), ExtentReports and Log4j2.

## 1. Scenario coverage

| Assignment step / expected validation | Implemented automation |
|---|---|
| Register a new user with unique email | `TestData` generates unique email and password; `RegistrationPage` registers it |
| Search for keyword `Book` | `SearchPage.searchAndAddTwoBooksToWishlist()` |
| Add any two books to Wishlist | Finds two live product cards whose names contain `Book`, then clicks their wishlist controls |
| Verify 2 wishlist products | Asserts exact row count and product names |
| Move both products to Cart | Selects wishlist row checkboxes and clicks Add to cart |
| Verify products moved to Cart | Asserts cart product names match selected wishlist products |
| Update one product quantity to 2 | Finds cart row by product name and updates quantity |
| Verify cart subtotal | Calculates sum of live unit price × quantity and compares with displayed Sub-Total |
| Invalid coupon | Applies invalid code and asserts visible rejection feedback |
| Logout | Asserts Log in link is visible and Log out link is absent |

All six validation criteria from Scenario 5 are asserted in the test code: registration, two wishlist products, successful cart migration, correct subtotal, invalid coupon rejection and successful logout.

## 2. Framework architecture

```text
Dyad_QA_Lead_Scenario5_Java_Selenium/
├── pom.xml
├── testng.xml
├── README.md
└── src/
    └── test/
        ├── java/com/dyad/qa/
        │   ├── config/Config.java
        │   ├── driver/DriverFactory.java
        │   ├── listeners/
        │   │   ├── ExtentManager.java
        │   │   └── ExtentTestNGListener.java
        │   ├── pages/
        │   │   ├── BasePage.java
        │   │   ├── RegistrationPage.java
        │   │   ├── SearchPage.java
        │   │   ├── WishlistPage.java
        │   │   ├── CartPage.java
        │   │   └── HeaderPage.java
        │   ├── tests/
        │   │   ├── BaseTest.java
        │   │   └── WishlistToCartTest.java
        │   └── utils/
        │       ├── TestData.java
        │       ├── MoneyUtils.java
        │       └── WaitUtils.java
        └── resources/log4j2.xml
```

### Why this structure?

- **Pages:** Locators and browser interactions are isolated in page objects.
- **Tests:** Business workflow and assertions stay in the test class.
- **DriverFactory:** Centralizes browser creation and teardown.
- **WaitUtils:** Uses explicit waits; no fixed `Thread.sleep()`.
- **TestData:** Generates a fresh customer for every run.
- **MoneyUtils:** Parses currency and performs precise `BigDecimal` calculations.
- **Listeners:** Generates the Extent HTML report.
- **Log4j2:** Writes timestamped execution logs to console and `logs/automation.log`.

## 3. Prerequisites

Install:
1. JDK 17 or later.
2. Apache Maven 3.9+.
3. Google Chrome (or Firefox / Microsoft Edge).
4. Internet access to the public demo application.

Check installation:

```bash
java -version
mvn -version
```

WebDriverManager downloads/manages the matching browser driver automatically. The first execution requires internet access.

## 4. Run the test

Open a terminal in the project root (the folder containing `pom.xml`).

### Windows

```bash
mvn clean test
```

### macOS / Linux

```bash
mvn clean test
```

This command:
- Compiles the Java project.
- Runs the TestNG suite in `testng.xml`.
- Opens Chrome by default.
- Executes the complete Scenario 5 workflow.
- Generates Extent and TestNG reports.
- Writes structured application logs.
- Captures a screenshot if the test fails.

### Run in headless Chrome

```bash
mvn clean test -Dheadless=true
```

### Run using Firefox

```bash
mvn clean test -Dbrowser=firefox
```

### Run using Edge

```bash
mvn clean test -Dbrowser=edge
```

### Override application URL

```bash
mvn clean test -DbaseUrl=https://demowebshop.tricentis.com
```

### Run a specific TestNG test method

```bash
mvn clean test -Dtest=WishlistToCartTest#wishlistToCartValidation
```

## 5. Reports and logs

After execution, inspect:

| Output | Location |
|---|---|
| Extent HTML report | `reports/extent-report.html` |
| Failure screenshots | `reports/screenshots/` |
| Log4j2 execution log | `logs/automation.log` |
| TestNG report | `target/surefire-reports/index.html` |
| Maven test output | `target/surefire-reports/` |

Open the Extent report in a browser:

**Windows**
```bash
start reports/extent-report.html
```

**macOS**
```bash
open reports/extent-report.html
```

**Linux**
```bash
xdg-open reports/extent-report.html
```

## 6. Test data and calculation

The email is generated at runtime using the current timestamp and a random suffix. This avoids registration collisions between test runs.

The expected subtotal is not hardcoded. It is calculated from the cart's live unit prices and quantities:

```text
Expected Subtotal = Σ (Unit Price × Quantity)
```

`BigDecimal` is used rather than `double` to avoid binary floating-point currency precision errors.

## 7. Assumptions and limitations

1. The public demo website is available and permits new registrations.
2. Search results for `Book` contain at least two products with "Book" in their product names.
3. The wishlist exposes row-level checkboxes and a bulk Add to cart action.
4. The cart's Sub-Total excludes shipping and tax; it is the sum of product prices multiplied by quantities.
5. The invalid coupon produces visible rejection feedback. The assertion checks the business meaning rather than a brittle exact sentence.
6. The assignment ends at logout; checkout and payment are intentionally out of scope.
7. The demo is a shared public environment. Product catalogue, site markup, availability, or anti-abuse controls can change. Inspect the current DOM and update page-object locators if the site changes.
8. The project is source-complete but must be run against the live site in your environment before submission. Do not claim a passing execution until the generated report confirms it.

## 8. Suggested Git commits

Make genuine incremental commits as you build and verify:

```bash
git init
git add pom.xml testng.xml
git commit -m "Initialize Maven Selenium TestNG project"

git add src/test/java/com/dyad/qa/config src/test/java/com/dyad/qa/driver
git commit -m "Add browser factory and framework configuration"

git add src/test/java/com/dyad/qa/pages
git commit -m "Implement POM classes for registration and shopping flow"

git add src/test/java/com/dyad/qa/utils src/test/resources
git commit -m "Add test data utilities waits and logging"

git add src/test/java/com/dyad/qa/listeners src/test/java/com/dyad/qa/tests
git commit -m "Automate wishlist to cart scenario with assertions and reporting"

git add README.md
git commit -m "Document setup execution and assessment coverage"
```

Do not commit generated reports, logs, screenshots, browser binaries, or personal credentials. Add them to `.gitignore` if you choose to commit the project to GitHub.
