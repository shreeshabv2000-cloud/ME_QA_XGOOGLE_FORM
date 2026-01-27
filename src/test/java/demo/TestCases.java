package demo;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

/**
 * TestCases class contains the end-to-end automation
 * flow for filling and submitting the Google Form.
 */
public class TestCases {

    // ChromeDriver instance used to control the browser
    ChromeDriver driver;

    // Wrapper object to reuse common Selenium actions
    Wrappers wrappers = new Wrappers();

    /**
     * testCase01 automates the complete Google Form submission
     * including text fields, radio buttons, dropdowns, date, and time.
     */
    @Test
    public void testCase01() throws InterruptedException {

        // Explicit wait to handle dynamic elements
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Navigate to the Google Form URL
        driver.get(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        // Wait for the page to load completely
        Thread.sleep(4000);

        // Enter candidate name
        wrappers.enterName(driver, "Crio Learner");

        // Enter motivation message with timestamp
        wrappers.entermsgWithTime(driver, "I want to be the best QA Engineer!");

        // Select experience range radio button
        wrappers.selectExperience(driver, "0 - 2");

        // Select multiple subjects from checkboxes
        List<String> subjectsTobeSelected = List.of("Java", "Selenium", "TestNG");
        wrappers.selectSubjects(driver, subjectsTobeSelected);

        // Select salutation from dropdown
        wrappers.selectAdress(driver, "Mrs");

        // Select date as current date minus given days
        wrappers.selectDate(driver, 7);

        // Set hour and minute values
        wrappers.setTime(driver, "07", "30");

        // Log successful form filling
        System.out.println("Form Successfully filled");

        // Click on Submit button
        WebElement submitBtn = driver.findElement(By.xpath("//span[text()='Submit']"));
        wrappers.clickOnBtn(driver, submitBtn);

        // Wait for success message after submission
        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='vHW8K']"))
        );

        // Print success confirmation message
        System.out.println(successMsg.getText());
    }

    /**
     * Initializes Chrome browser with logging
     * before executing test cases.
     */
    @BeforeTest
    public void startBrowser() {

        // Configure logging properties
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Enable browser and driver logs
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        // Set ChromeDriver log file location
        System.setProperty(
            ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
            "build/chromedriver.log"
        );

        // Launch Chrome browser
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    /**
     * Closes the browser after test execution
     * to release system resources.
     */
    @AfterTest
    public void endTest() throws InterruptedException {

        // Wait before closing browser
        Thread.sleep(3000);

        if (driver != null) {
            driver.quit();
        }
    }
}
