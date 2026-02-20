package ALERTPACKAGE;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
    public class HandlingJSpopup {

        public static void main(String[] args) {
            // TODO Auto-generated method stub
            try {
                WebDriver driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.get("https://vinothqaacademy.com/alert-and-popup/");
                driver.findElement(By.xpath("//button[@name='alertbox']")).click();
                Thread.sleep(2000);
                Alert alertObj = driver.switchTo().alert();
                alertObj.accept();
                driver.findElement(By.xpath("//button[@name='confirmalertbox']")).click();
                Thread.sleep(2000);
                alertObj.dismiss();
                driver.findElement(By.xpath("//button[@name='promptalertbox1234']")).click();
                //Thread.sleep(2000);
                //alertObj.dismiss();
                //driver.findElement(By.xpath()).click();
                //Thread.sleep(2000);
                alertObj.sendKeys("yes!!");
                Thread.sleep(2000);
                alertObj.accept();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
/*
    public static void main(String[] args)
    {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
*/