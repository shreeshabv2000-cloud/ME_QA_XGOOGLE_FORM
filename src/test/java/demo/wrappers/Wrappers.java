package demo.wrappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {

    public void sampleMethod() {
        System.out.println("Wrappers class ready");
    }

    public void enterName(WebDriver driver, String name) {

        WebElement nameBox = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
        clickOnBtn(driver, nameBox);
        nameBox.sendKeys(name);
    }

    public void entermsgWithTime(WebDriver driver, String msg) {

        WebElement textArea = driver.findElement(By.xpath("//textarea"));
        String value = msg + System.currentTimeMillis();

        clickOnBtn(driver, textArea);
        textArea.sendKeys(value);
    }

    public void clickOnBtn(WebDriver driver, WebElement element) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void selectExperience(WebDriver driver, String experience) {

        WebElement exp = driver.findElement(
            By.xpath("//span[@class='H2Gmcc tyNBNd']//span[contains(text(),'" + experience + "')]")
        );
        clickOnBtn(driver, exp);
    }

    public void selectSubjects(WebDriver driver, List<String> expectedSubjects) {

        List<WebElement> allSubjects =
            driver.findElements(By.xpath("//div[@class='ulDsOb']/span[contains(@class,'n5vBHf')]"));

        for (WebElement subject : allSubjects) {
            if (expectedSubjects.contains(subject.getText())) {
                clickOnBtn(driver, subject);
            }
        }
    }

    public void selectAdress(WebDriver driver, String givenAddress) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement choose =
            wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='vRMGwf oJeWuf'][text()='Choose']")));

        clickOnBtn(driver, choose);
        Thread.sleep(2000);

        List<WebElement> options =
            driver.findElements(By.xpath("//div[contains(@class,'ncFHed')]//div[contains(@class,'OIC90c')]"));

        for (WebElement option : options) {
            if (option.getText().equals(givenAddress)) {
                clickOnBtn(driver, option);
                break;
            }
        }
    }

    public void selectDate(WebDriver driver, int givenDay) {

        LocalDate date = LocalDate.now().minusDays(givenDay);
        String formattedDate =
            date.format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
        dateInput.sendKeys(formattedDate);
    }

    public void setTime(WebDriver driver, String hour, String min) {

        driver.findElement(By.xpath("//input[@aria-label='Hour']")).sendKeys(hour);
        driver.findElement(By.xpath("//input[@aria-label='Minute']")).sendKeys(min);
    }
}
