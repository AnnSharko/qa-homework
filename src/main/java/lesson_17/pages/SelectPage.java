package lesson_17.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class SelectPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public SelectPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private By selectTab = By.xpath("//div[text()='Select']");
    private By selectCountry = By.cssSelector("select[data-lol='SelectCountry']");
    private By selectLanguage = By.id("SelectLanguage");
    private By selectType = By.xpath("//select[@title='Select type']");
    private By startDay = By.cssSelector("input[data-calendar='1']");
    private By endDay = By.cssSelector("input[data-calendar='2']");
    private By multiSelect = By.id("MultipleSelect");
    private By searchButton = By.cssSelector("button[name='SelectPageSearchButton']");
    private By resultMessage = By.xpath("//h2[contains(text(),'we did not find any courses')]");

    public void selectCourseOptions() {
        wait.until(ExpectedConditions.elementToBeClickable(selectTab)).click();

        wait.until(ExpectedConditions.elementToBeClickable(selectCountry));
        driver.findElement(selectCountry).click();
        driver.findElement(selectCountry).findElement(By.xpath(".//option[text()='USA']")).click();

        driver.findElement(selectLanguage).click();
        driver.findElement(selectLanguage).findElement(By.xpath(".//option[text()='English']")).click();

        driver.findElement(selectType).click();
        driver.findElement(selectType).findElement(By.xpath(".//option[text()='Testing']")).click();
    }

    public void setDatesAndSearch() throws InterruptedException {
        LocalDate today = LocalDate.now();
        LocalDate nextMonday = today.with(DayOfWeek.MONDAY);
        if (!today.getDayOfWeek().equals(DayOfWeek.SUNDAY)) {
            nextMonday = nextMonday.plusWeeks(1);
        }
        String nextMondayStr = nextMonday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate endDate = nextMonday.plusWeeks(2);
        String endDateStr = endDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];",
                driver.findElement(startDay), nextMondayStr);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];",
                driver.findElement(endDay), endDateStr);

        WebElement selectElement = driver.findElement(multiSelect);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selectElement);

        Select multiSelectDropdown = new Select(selectElement);
        if (multiSelectDropdown.isMultiple()) {
            multiSelectDropdown.selectByVisibleText("AQA Python");

            WebElement javaOption = selectElement.findElement(By.xpath(".//option[text()='AQA Java']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", javaOption);
            Thread.sleep(500);
            multiSelectDropdown.selectByVisibleText("AQA Java");
        }

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void verifyNoCoursesMessage() {
        String actual = wait.until(ExpectedConditions.visibilityOfElementLocated(resultMessage)).getText();
        if (!actual.contains("Unfortunately, we did not find any courses matching your chosen criteria.")) {
            throw new AssertionError("Expected no courses message, but got: " + actual);
        }
    }
}



