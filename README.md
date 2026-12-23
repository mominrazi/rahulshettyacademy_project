# 🧪 Rahul Shetty Academy Web Test Automation Framework (Java, Selenium, TestNG)

An end-to-end automated testing framework built with **Java, Selenium WebDriver, and TestNG** to validate interactive web components, assertions, data-driven workflows, and parallel test execution on the [Rahul Shetty Academy Automation Practice](https://rahulshettyacademy.com) platform.

---

## 🚀 Key Features & Automated Scenarios

* **End-to-End UI Component Validation (`project_EasyPracticeTest.java`):** Automated handling of radio buttons, checkboxes, static/dynamic dropdowns, text fields, alerts, iframes, window handles, web tables, and mouse hover actions.
* **Hard & Soft Assertions (`Assertions_.java`):** Structured verification of page titles, element visibility, and dynamic UI states using TestNG assertions.
* **Data-Driven & Parameterized Testing (`Data_provider.java`, `Data_taker.java`):** Parameterized test execution using TestNG `@DataProvider` for testing multiple input sets efficiently.
* **TestNG Lifecycle & Annotations (`methods_TESTNG.java`):** Organized execution flow utilizing `@BeforeMethod`, `@AfterMethod`, `@Test`, priority ordering, and grouping.
* **Multi-Threaded Parallel Execution (`parallel_testing.java`):** Concurrent browser test execution configured for faster regression feedback.
* **HTML Test Reporting (`Extent_tes_report.java`):** Integrated **ExtentReports** to generate detailed HTML execution reports with pass/fail status logs.

---

## 🛠️ Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Reporting:** ExtentReports
* **IDE:** Eclipse IDE

---

## 📂 Project Structure

```text
rahulshettyacademy_project
├── TESTNG
│   ├── project_EasyPracticeTest.java   # End-to-end Rahul Shetty Academy UI & element validation suite
│   ├── Assertions_.java                # Hard and soft assertion test cases
│   ├── Data_provider.java              # Parameterized data-driven testing with @DataProvider
│   ├── Data_taker.java                 # External test data consumption tests
│   ├── Extent_tes_report.java          # ExtentReports HTML report generation
│   ├── methods_TESTNG.java             # Reusable TestNG helper methods & annotations
│   └── parallel_testing.java           # Multi-threaded parallel test execution
└── README.md
```

---

## ⚙️ How to Run the Tests

1. **Clone the repository:**
   ```bash
   git clone https://github.com/mominrazi/rahulshettyacademy_project.git
   ```
2. **Import into Eclipse / IntelliJ IDEA:**
   * Open **File > Import > Existing Projects into Workspace** (or add the `TESTNG` package to your Maven/TestNG Java project with Selenium, TestNG, and ExtentReports dependencies).
3. **Execute the Tests:**
   * Right-click **`project_EasyPracticeTest.java`** (or any test class inside `TESTNG`) and select **Run As > TestNG Test**.
