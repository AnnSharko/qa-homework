package lesson_17.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import urls.Links;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By emailInput = By.xpath("//input[@name='email']");
    private By passwordInput = By.name("password");
    private By loginButton = By.xpath("//button[text()='Sign in']");

    private By selectPageLink = By.xpath("//div[div[text()='AQA Practice']]");
    private By dragDropPageLink = By.xpath("//div[text()='Drag & Drop']");
    private By alertsPageLink = By.xpath("//div[text()='Actions, Alerts & Iframes']");


    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openLoginPage() {
        driver.get(Links.ANDERSEN.getLink());
    }

    public void login(String email, String password) {
        setInput(emailInput, email);
        setInput(passwordInput, password);
        clickWhenClickable(loginButton);
    }

    public void goToSelectPage() {
        clickWhenClickable(selectPageLink);
    }

    public void goToDragDropPage() {
        clickWhenClickable(selectPageLink);
        wait.until(ExpectedConditions.elementToBeClickable(dragDropPageLink));
        clickWhenClickable(dragDropPageLink);
    }

    public void goToAlertsPage() {
        clickWhenClickable(selectPageLink);
        wait.until(ExpectedConditions.elementToBeClickable(alertsPageLink));
        clickWhenClickable(alertsPageLink);
    }

    private void setInput(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    private void clickWhenClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
}


