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

public class TestCases {

    ChromeDriver driver;
    Wrappers wrappers = new Wrappers();

    @Test
    public void testCase01() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        Thread.sleep(4000);

        wrappers.enterName(driver, "Crio Learner");
        wrappers.entermsgWithTime(driver, "I want to be the best QA Engineer!");

        wrappers.selectExperience(driver, "0 - 2");

        List<String> subjectsTobeSelected = List.of("Java", "Selenium", "TestNG");
        wrappers.selectSubjects(driver, subjectsTobeSelected);

        wrappers.selectAdress(driver, "Mrs");

        wrappers.selectDate(driver, 7);
        wrappers.setTime(driver, "07", "30");

        System.out.println("Form Successfully filled");

        WebElement submitBtn = driver.findElement(By.xpath("//span[text()='Submit']"));
        wrappers.clickOnBtn(driver, submitBtn);

        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='vHW8K']"))
        );

        System.out.println(successMsg.getText());
    }

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);

        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(
            ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
            "build/chromedriver.log"
        );

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() throws InterruptedException {

        Thread.sleep(3000);

        if (driver != null) {
            driver.quit();
        }
    }
}
