package ScreenShotPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class instaloginhomescreenshot {
    public static void main(String []args) {
        try {
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            Thread.sleep(1000);
            driver.get("https://www.instagram.com/");
            driver.findElement(By.xpath("//input[@name='username']")).sendKeys("kpgc1998@yahoo.com");
            driver.findElement(By.xpath("//input[@type='password']")).sendKeys("iasGOPI.2024");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
