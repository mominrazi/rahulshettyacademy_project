# 🧪 Rahul Shetty Academy Web Test Automation Framework (Java, Selenium, TestNG)

An end-to-end automated testing framework built with **Java, Selenium WebDriver, TestNG, and Maven** to validate interactive web components, synchronization mechanisms, and user workflows on the [Rahul Shetty Academy Automation Practice](https://rahulshettyacademy.com) platform.

---

## 🚀 Key Features & Automated Scenarios

* **UI Component & Form Validation:** Automated handling of radio buttons, checkboxes, static/dynamic dropdowns, and text input fields.
* **Advanced Browser & Frame Interactions:** Automated testing of JavaScript alerts/confirmations, single and nested `iframes`, multiple browser tabs/windows (`WindowHandles`), mouse hover actions (`Actions`), and drag-and-drop workflows.
* **Dynamic Web Tables & Link Verification:** Automated parsing of HTML web table rows/columns and extraction/validation of all page links.
* **Synchronization & JS Execution:** Implemented Implicit Waits, Explicit Waits (`WebDriverWait`), and `JavascriptExecutor` for reliable interaction with dynamic elements.
* **Data-Driven & Parameterized Testing:** Configured TestNG `@DataProvider` and reusable test methods (`Data_provider.java`, `Data_taker.java`, `methods_TESTNG.java`) alongside hard/soft assertions (`Assertions_.java`).
* **Modular Suite & Parallel Execution:** Configured custom TestNG XML runners (`testng.xml`, `smoketestng.xml`, and `paralleltestng.xml`) for smoke and parallel test execution.
* **HTML Test Reporting:** Integrated **ExtentReports** (`Extent_tes_report.java`) to generate detailed execution reports with pass/fail status logs.

---

## 🛠️ Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Test Framework:** TestNG
* **Build & Dependency Management:** Maven (`pom.xml`)
* **Reporting:** ExtentReports

---

## 📂 Project Structure

```text
rahulshettyacademy_project
├── Project_RahulShettyAcademy
│   ├── src/test/java
│   │   ├── Selenium_java/         # Core WebDriver scripts (Alerts, Dropdowns, Frames, Tables, Waits, Windows, Actions)
│   │   └── TESTNG/                # TestNG suites (project_EasyPracticeTest, Assertions, DataProvider, Parallel & ExtentReports)
│   ├── pom.xml                    # Maven dependencies and build configuration
│   ├── testng.xml                 # Master TestNG execution suite
│   ├── smoketestng.xml            # Smoke test suite configuration
│   └── paralleltestng.xml         # Parallel execution suite configuration
└── README.md
```

---

## ⚙️ How to Run the Tests

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. **Import into Eclipse / IntelliJ IDEA:**
   * Select **File > Import > Maven > Existing Maven Projects** and choose the `Project_RahulShettyAcademy` folder.
3. **Execute the Test Suites:**
   * Right-click **`testng.xml`** (or `project_EasyPracticeTest.java`) and select **Run As > TestNG Suite**, or run via Maven:
   ```bash
   mvn test
   ```
