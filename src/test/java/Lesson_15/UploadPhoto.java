package Lesson_15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.time.Duration;

import java.io.File;
import java.time.Duration;
public class UploadPhoto {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {

            driver.get("https://qa-course-01.andersenlab.com/login");
            Thread.sleep(3000);

            driver.findElement(By.xpath("//input[@name='email']")).sendKeys("ann.sharko5@example.com");
            driver.findElement(By.name("password")).sendKeys("TestPassword123!");
            driver.findElement(By.xpath("//button[text()='Sign in']")).click();
            Thread.sleep(3000);

            driver.findElement(By.xpath("//img[contains(@src, 'upload_photo')]")).click();

            WebElement fileInput = driver.findElement(By.cssSelector("input[type='file']"));
            File file = new File("C:\\Users\\ASUS\\Downloads\\test.png");
            fileInput.sendKeys(file.getAbsolutePath());


            WebElement closeButton = driver.findElement(By.cssSelector("img[alt='Close']"));
            closeButton.click();

            System.out.println("Photo uploaded.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

