package Lesson_15;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import utils.DriverManager;

import java.util.ArrayList;
import java.util.List;

public class MultipleWindowsTest {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = DriverManager.getDriver();

        List<String> urls = new ArrayList<>();
        urls.add("http://www.automationpractice.pl/index.php");
        urls.add("https://zoo.waw.pl/");
        urls.add("https://www.w3schools.com/");
        urls.add("https://www.clickspeedtester.com/click-counter/");
        urls.add("https://andersenlab.com/");

        List<String> windowHandles = new ArrayList<>();
        String originalWindow = driver.getWindowHandle();

        for (String url : urls) {
            driver.switchTo().newWindow(WindowType.WINDOW);
            driver.get(url);
            Thread.sleep(1000);
            windowHandles.add(driver.getWindowHandle());
        }

        for (String handle : windowHandles) {
            driver.switchTo().window(handle);
            Thread.sleep(500);
            String title = driver.getTitle();
            String currentUrl = driver.getCurrentUrl();
            System.out.println("TITLE: " + title);
            System.out.println("URL: " + currentUrl);

            if (title.toLowerCase().contains("zoo")) {
                System.out.println("Closing Zoo page...");
                driver.close();
            }
        }

        driver.switchTo().window(originalWindow);

        DriverManager.quitDriver();
    }
}

