package ALERTPACKAGE;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class assignpopup {
    public static void main(String[] args)
    {
        try
        {
            WebDriver driver =new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.hyrtutorials.com/p/alertsdemo.html");
            driver.findElement(By.xpath("//button[@id='alertBox']")).click();
            Thread.sleep(2000);
            Alert alertObj = driver.switchTo().alert();
            alertObj.accept();
            driver.findElement(By.xpath("//button[@id='confirmBox']")).click();
            Thread.sleep(2000);
            alertObj.dismiss();
            driver.findElement(By.xpath("//button[@id='promptBox']")).click();
            alertObj.accept();
            alertObj.sendKeys("handling popups");
            Thread.sleep(1000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}