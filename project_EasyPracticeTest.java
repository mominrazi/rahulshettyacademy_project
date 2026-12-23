package TESTNG;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class project_EasyPracticeTest {

    WebDriver driver;
    ExtentReports report;
    ExtentTest test;

    @BeforeClass
    public void startReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter(
            System.getProperty("user.dir") + "/test-output/PracticeReport.html"
        );
        report = new ExtentReports();
        report.attachReporter(spark);
    }

    @BeforeMethod
    public void openBrowser(ITestResult result) {
        test = report.createTest(result.getMethod().getMethodName());
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    }

    @Test(priority = 1)
    public void testRadioAndCheckbox() {
        WebElement radio2 = driver.findElement(By.cssSelector("input[value='radio2']"));
        radio2.click();
        assertTrue(radio2.isSelected());

        WebElement checkbox1 = driver.findElement(By.id("checkBoxOption1"));
        checkbox1.click();
        assertTrue(checkbox1.isSelected());
    }

    @Test(priority = 2)
    public void testDropdown() {
        Select dropdown = new Select(driver.findElement(By.id("dropdown-class-example")));
        dropdown.selectByVisibleText("Option2");
        assertEquals(dropdown.getFirstSelectedOption().getText(), "Option2");
    }

    @Test(priority = 3)
    public void testAlert() {
        driver.findElement(By.id("name")).sendKeys("Momin");
        driver.findElement(By.id("alertbtn")).click();

        Alert alert = driver.switchTo().alert();
        assertTrue(alert.getText().contains("Momin"));
        alert.accept();
    }

    @Test(priority = 4)
    public void testHideAndShow() {
        WebElement box = driver.findElement(By.id("displayed-text"));

        driver.findElement(By.id("hide-textbox")).click();
        assertTrue(!box.isDisplayed());

        driver.findElement(By.id("show-textbox")).click();
        assertTrue(box.isDisplayed());
    }

    @Test(priority = 5)
    public void testMouseHover() {
        WebElement hoverBtn = driver.findElement(By.id("mousehover"));
        new Actions(driver).moveToElement(hoverBtn).perform();

        driver.findElement(By.xpath("//a[text()='Top']")).click();
        assertTrue(driver.getCurrentUrl().contains("#top"));
    }

    @AfterMethod
    public void closeBrowser(ITestResult result) {
        if (!result.isSuccess()) {
            test.fail(result.getThrowable());
        } else {
            test.pass("Test Passed");
        }
        driver.quit();
    }

    @AfterClass
    public void saveReport() {
        report.flush();
    }
}
