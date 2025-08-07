package lesson_17.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    private By confirmButton = By.xpath("//button[text()='Confirm']");
    private By getDiscountButton = By.xpath("//button[text()='Get Discount']");
    private By cancelCourseButton = By.cssSelector("button[data-test-id='PromptButton']");

    private By resultAlert1 = By.xpath("//span[contains(text(),'Congratulations, you have successfully enrolled in the course')]");
    private By resultAlert2 = By.xpath("//span[contains(.,'10% discount on the second course')]");
    private By resultAlert3 = By.xpath("//span[contains(text(),'Your course application has been cancelled. Reason:')]");

    private By alertIframe = By.cssSelector("iframe[title='Finish your registration']");

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.actions = new Actions(driver);
    }

    public void handleAllAlerts() {
        switchToAlertIframe();

        handleConfirmAlert();
        handleDiscountAlert();
        handleCancelAlert();

        driver.switchTo().defaultContent();
    }

    private void switchToAlertIframe() {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(alertIframe));
    }

    public void handleConfirmAlert() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton)).click();

        Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("First alert text: " + alert1.getText());
        alert1.accept();

        // Wait for the success message outside the alert
        waitForResultMessage(resultAlert1);
    }

    public void handleDiscountAlert() {
        WebElement discountBtn = wait.until(ExpectedConditions.elementToBeClickable(getDiscountButton));
        actions.doubleClick(discountBtn).perform();

        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Second alert text: " + alert2.getText());
        alert2.accept();

        waitForResultMessage(resultAlert2);
    }

    public void handleCancelAlert() {
        WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(cancelCourseButton));
        actions.contextClick(cancelBtn).perform();

        Alert alert3 = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Third alert text: " + alert3.getText());
        alert3.sendKeys("Test");
        alert3.accept();

        waitForResultMessage(resultAlert3);
    }

    private void waitForResultMessage(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}