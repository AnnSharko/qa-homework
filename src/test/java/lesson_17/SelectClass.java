package lesson_17;

import org.apache.commons.io.input.TaggedReader;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverManager;
import org.openqa.selenium.support.ui.Select;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Duration;



public class SelectClass {

    static WebDriver driver;static WebDriverWait wait;

    static class Locators {
        private static By email = By.xpath("//input[@name='email']");
        private static By password = By.name("password");
        private static By signIn = By.xpath("//button[text()='Sign in']");
        private static By aqaPractice = By.xpath("//div[div[text()='AQA Practice']]");
        private static By selectCountry = By.cssSelector("select[data-lol='SelectCountry']");
        private static By selectLanguage = By.id("SelectLanguage");
        private static By selectType = By.xpath("//select[@title='Select type']");
        private static By startDay = By.cssSelector("input[data-calendar='1']");
        private static By endDay = By.cssSelector("input[data-calendar='2']");
        private static By searchButton = By.cssSelector("button[name='SelectPageSearchButton']");
        private static By resultMessage = By.xpath("//h2[contains(text(),'we did not find any courses')]");
        private static By dragAndDrop = By.xpath("//div[text()='Drag & Drop']");
        private static By draggableItem1 = By.id("manual1");
        private static By draggableItem2 = By.id("manual2");
        private static By draggableItem3 = By.id("auto1");
        private static By draggableItem4 = By.id("auto2");
        private static By manualDropTarget1 = By.id("target-manual1");
        private static By manualDropTarget2 = By.id("target-manual2");
        private static By manualDropTarget3 = By.id("target-auto1");
        private static By manualDropTarget4 = By.id("target-auto2");
        private static By successMessage = By.xpath("//div[contains(text(),'Congratulations')]");
        private static By theLastButton = By.xpath("//div[text()='Actions, Alerts & Iframes']");
        private static By confirmButton = By.id("AlertButton");
        private static By getDiscountButton = By.xpath("//button[text()='Get Discount']");
        private static By cancelCourseButton = By.cssSelector("button[data-test-id='PromptButton']");
        private static By resultAlert1 = By.xpath("//span[contains(text(),'Congratulations, you have successfully enrolled in the course')]");
        private static By resultAlert2 = By.xpath("//span[contains(.,'10% discount on the second course')]");
        private static By resultAlert3 = By.xpath("//span[contains(text(),'Your course application has been cancelled. Reason:')]");


    }

    @BeforeMethod
    public void setUpDriver() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterMethod
    public void closeDriver() {
        driver.quit();
    }

    @Test
    public void selectCourse() throws InterruptedException {
        driver.get(Links.ANDERSEN.getLink());
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.email));
        driver.findElement(Locators.email).sendKeys("ann.sharko5@example.com");
        driver.findElement(Locators.password).sendKeys("TestPassword123!");
        driver.findElement(Locators.signIn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.aqaPractice));
        driver.findElement(Locators.aqaPractice).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Select']"))).click();

        driver.findElement(Locators.selectCountry).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='USA']"))).click();

        driver.findElement(Locators.selectLanguage).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='English']"))).click();

        driver.findElement(Locators.selectType).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='Testing']"))).click();


        LocalDate today = LocalDate.now();
        LocalDate nextMonday = today.with(DayOfWeek.MONDAY);
        if (!today.getDayOfWeek().equals(DayOfWeek.SUNDAY)) {
            nextMonday = nextMonday.plusWeeks(1);
        }
        String nextMondayStr = nextMonday.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate endDate = nextMonday.plusWeeks(2);
        String endDateStr = endDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", driver.findElement(Locators.startDay), nextMondayStr);
        ((JavascriptExecutor) driver).executeScript("arguments[0].value = arguments[1];", driver.findElement(Locators.endDay), endDateStr);


        WebElement selectElement = driver.findElement(By.id("MultipleSelect"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selectElement);

        Select multiSelect = new Select(selectElement);

        if (multiSelect.isMultiple()) {
            multiSelect.selectByVisibleText("AQA Python");


            WebElement javaOption = selectElement.findElement(By.xpath(".//option[text()='AQA Java']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", javaOption);
            Thread.sleep(500);

            multiSelect.selectByVisibleText("AQA Java");

            Thread.sleep(1000);
        } else {
            throw new IllegalStateException("The dropdown does not support multiple selections");
        }

        wait.until(ExpectedConditions.elementToBeClickable(Locators.searchButton)).click();


        By resultText = By.xpath("//h2[contains(text(),'we did not find any courses')]");
        String actualMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(resultText)).getText();
        Assert.assertTrue(actualMessage.contains("Unfortunately, we did not find any courses matching your chosen criteria."));
    }
    @Test
    public void DragAndDrop() {
        driver.get(Links.ANDERSEN.getLink());
        wait.until(ExpectedConditions.visibilityOfElementLocated(SelectClass.Locators.email));
        driver.findElement(SelectClass.Locators.email).sendKeys("ann.sharko5@example.com");
        driver.findElement(SelectClass.Locators.password).sendKeys("TestPassword123!");
        driver.findElement(SelectClass.Locators.signIn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SelectClass.Locators.aqaPractice));
        driver.findElement(SelectClass.Locators.aqaPractice).click();

        wait.until(ExpectedConditions.elementToBeClickable(Locators.dragAndDrop)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.draggableItem1));

        Actions actions = new Actions(driver);
        actions.pause(Duration.ofSeconds(3)).dragAndDrop(driver.findElement(Locators.draggableItem1), driver.findElement(Locators.manualDropTarget1))
                .release().build().perform();
        actions.pause(Duration.ofSeconds(3)).dragAndDrop(driver.findElement(Locators.draggableItem2), driver.findElement(Locators.manualDropTarget2))
                .release().build().perform();
        actions.pause(Duration.ofSeconds(3)).dragAndDrop(driver.findElement(Locators.draggableItem3), driver.findElement(Locators.manualDropTarget3))
                .release().build().perform();
        actions.pause(Duration.ofSeconds(3)).dragAndDrop(driver.findElement(Locators.draggableItem4), driver.findElement(Locators.manualDropTarget4))
                .release().build().perform();
        By successMessage = By.xpath("//div[contains(text(),'Congratulations')]");

        String actualMessage = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(successMessage))
                .getText();


        Assert.assertEquals(actualMessage, "Congratulations! Let's test for the best!");
    }

    @Test
    public void TaskThree() {
        driver.get(Links.ANDERSEN.getLink());
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.email));
        driver.findElement(Locators.email).sendKeys("ann.sharko5@example.com");
        driver.findElement(Locators.password).sendKeys("TestPassword123!");
        driver.findElement(Locators.signIn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.aqaPractice));
        driver.findElement(Locators.aqaPractice).click();
        wait.until(ExpectedConditions.elementToBeClickable(Locators.theLastButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(Locators.confirmButton)).click();

        Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert1.getText(), "You have called alert!");
        System.out.println("First alert text: " + alert1.getText());
        alert1.accept();

        WebElement resultMsg1 = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.resultAlert1));
        Assert.assertTrue(resultMsg1.getText().contains("Congratulations"));

        WebElement discountBtn = wait.until(ExpectedConditions.elementToBeClickable(Locators.getDiscountButton));
        Actions actions = new Actions(driver);
        actions.doubleClick(discountBtn).perform();

        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert2.getText(), "Are you sure you want to apply the discount?");
        System.out.println("Second alert text: " + alert2.getText());
        alert2.accept();

        WebElement resultMsg2 = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.resultAlert2));
        Assert.assertTrue(resultMsg2.getText().contains("10% discount"));

        WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(Locators.cancelCourseButton));
        actions.contextClick(cancelBtn).perform();

        Alert alert3 = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert3.getText(), "Here you may describe a reason why you are cancelling your registration (or leave this field empty).");
        alert3.sendKeys("Test");
        alert3.accept();

        WebElement resultMsg3 = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.resultAlert3));
        Assert.assertTrue(resultMsg3.getText().contains("Test"));
    }


}



