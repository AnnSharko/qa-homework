package Lesson_15;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.DriverManager;

public class RegistrationTests {
    public static void main(String[] args) {
        WebDriver driver = DriverManager.getDriver();

        try {
            driver.get("https://qa-course-01.andersenlab.com/registration");
            Thread.sleep(3000);

            driver.findElement(By.name("firstName")).sendKeys("Ann");
            driver.findElement(By.name("lastName")).sendKeys("Shark");
            driver.findElement(By.name("dateOfBirth")).sendKeys("01/01/1995");
            driver.findElement(By.name("dateOfBirth")).sendKeys(Keys.ESCAPE);
            Thread.sleep(2000);
            driver.findElement(By.name("email")).sendKeys("ann.sharko10@example.com");
            driver.findElement(By.name("password")).click();
            driver.findElement(By.name("password")).sendKeys("TestPassword123!");
            driver.findElement(By.name("passwordConfirmation")).sendKeys("TestPassword123!");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//button[text()='Submit']")).click();

            Thread.sleep(5000);

            driver.findElement(By.xpath("//input[@name='email']")).sendKeys("ann.sharko10@example.com");
            driver.findElement(By.name("password")).sendKeys("TestPassword123!");
            driver.findElement(By.xpath("//button[text()='Sign in']")).click();
            Thread.sleep(5000);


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

            driver.get("https://qa-course-01.andersenlab.com/login");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[text()='Sign in']")).click();
            Thread.sleep(3000);

            try {
                WebElement errorMsg = driver.findElement(By.xpath("//span[contains(@class, 'text-rose-500') and text()='Required']"));
                if (errorMsg.isDisplayed()) {
                    System.out.println("Negative Login Test Passed");
                } else {
                    System.out.println("Negative Login Test Failed");
                }
            } catch (Exception e) {
                System.out.println("Negative Login Test Failed");
            }
            driver.get("https://qa-course-01.andersenlab.com/registration");
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[text()='Submit']")).click();
            Thread.sleep(3000);

            try {
                WebElement errorMsg = driver.findElement(By.xpath("//span[contains(@class, 'text-rose-500') and normalize-space(text())='Required']")
                );
                if (errorMsg.isDisplayed()) {
                    System.out.println("Negative Registration Test Passed");
                } else {
                    System.out.println("Negative Registration Test Failed");
                }
            } catch (Exception e) {
                System.out.println("Negative Registration Test Failed");
            }

        } catch (Exception e) {
            System.out.println("Test Failed with error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}


