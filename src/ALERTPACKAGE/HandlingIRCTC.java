package ALERTPACKAGE;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandlingIRCTC {
    public static void main(String[] args)
    {
        try {
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.irctc.co.in/nget/train-search");
            //driver.findElement(By.xpath("//button[type='submit']")).click();
            Alert alertObj=driver.switchTo().alert();
            alertObj.accept();
            alertObj.dismiss();
            driver.findElement(By.xpath("//button[type='submit']")).click();
            driver.findElement(By.xpath("//button[class='btn btn-primary']")).click();
            driver.findElement(By.xpath("//input[@aria-label='Enter From station. Input is Mandatory.']")).sendKeys("kacheguda");
            driver.findElement(By.xpath("//input[@arialabel='Enter To station. Input is Mandatory.']")).sendKeys("tirupati");
            driver.findElement(By.xpath("//button[@type='submit']"));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }
}
