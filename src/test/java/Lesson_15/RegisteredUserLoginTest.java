package Lesson_15;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RegisteredUserLoginTest {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://qa-course-01.andersenlab.com/login");
            driver.findElement(By.xpath("//input[@name='email']")).sendKeys("ann.sharko5@example.com");
            driver.findElement(By.name("password")).sendKeys("TestPassword123!");
            driver.findElement(By.xpath("//button[text()='Sign in']")).click();
            Thread.sleep(5000);

            System.out.println("Login attempted.");
            try {
                WebElement signOutDiv = driver.findElement(By.xpath("//div[@class='my-auto' and text()='Sign Out']"));
                if (signOutDiv.isDisplayed()) {
                    System.out.println("Login Passed");
                } else {
                    System.out.println("Login Failed");
                }
            } catch (Exception e) {
                System.out.println("Login Failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close browser
            driver.quit();
        }
    }
}

