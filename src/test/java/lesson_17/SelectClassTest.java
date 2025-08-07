package lesson_17.tests;

import lesson_17.pages.AlertsPage;
import lesson_17.pages.DragDropPage;
import lesson_17.pages.LoginPage;
import lesson_17.pages.SelectPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import urls.Links;
import utils.DriverManager;

import java.time.Duration;

import static utils.DriverManager.driver;

public class SelectClassTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private LoginPage loginPage;
    private SelectPage selectPage;
    private DragDropPage dragDropPage;
    private AlertsPage alertPage;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        loginPage = new LoginPage(driver, wait);
        selectPage = new SelectPage(driver, wait);
        dragDropPage = new DragDropPage(driver, wait);
        alertPage = new AlertsPage(driver, wait);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testSelectCourse() throws InterruptedException {
        loginPage.openLoginPage();
        loginPage.login("ann.sharko5@example.com", "TestPassword123!");
        loginPage.goToSelectPage();
        selectPage.selectCourseOptions();
        selectPage.setDatesAndSearch();
        selectPage.verifyNoCoursesMessage();
    }

    @Test
    public void testDragAndDrop() {
        driver.get(Links.ANDERSEN.getLink());
        loginPage.login("ann.sharko5@example.com", "TestPassword123!");
        loginPage.goToDragDropPage();
        dragDropPage.performDragAndDrop();
        dragDropPage.verifySuccessMessage();
    }



@Test
public void alertsAndIframesTest(){
    driver.get(Links.ANDERSEN.getLink());
    loginPage.login("ann.sharko5@example.com", "TestPassword123!");
    loginPage.goToAlertsPage();
    alertPage.handleAllAlerts();
}
}
