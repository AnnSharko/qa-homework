package lesson_17.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DragDropPage {

    private WebDriver driver;
    private WebDriverWait wait;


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

    public DragDropPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openDragAndDropTab() {
        wait.until(ExpectedConditions.elementToBeClickable(dragAndDrop)).click();
    }

    public void performDragAndDrop() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(draggableItem1));

        Actions actions = new Actions(driver);
        actions
                .dragAndDrop(driver.findElement(draggableItem1), driver.findElement(manualDropTarget1))
                .pause(Duration.ofSeconds(1))
                .dragAndDrop(driver.findElement(draggableItem2), driver.findElement(manualDropTarget2))
                .pause(Duration.ofSeconds(1))
                .dragAndDrop(driver.findElement(draggableItem3), driver.findElement(manualDropTarget3))
                .pause(Duration.ofSeconds(1))
                .dragAndDrop(driver.findElement(draggableItem4), driver.findElement(manualDropTarget4))
                .perform();
    }


    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void verifySuccessMessage() {
        String actualMessage = wait.until(ExpectedConditions
                .visibilityOfElementLocated(successMessage)).getText();

        if (!actualMessage.equals("Congratulations! Let's test for the best!")) {
            throw new AssertionError("Expected success message not found. Found: " + actualMessage);
        }
    }
}