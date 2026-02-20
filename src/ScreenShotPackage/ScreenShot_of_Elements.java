package ScreenShotPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.Duration;

public class ScreenShot_of_Elements {
    public static void main(String[] args)
    {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.flipkart.com/");
            WebElement flipkartLogo= driver.findElement(By.xpath("//img[@title='Flipkart']"));
            File tempFile=flipkartLogo.getScreenshotAs(OutputType.FILE);
            File srcfile=new File("C:\\Users\\GOPICHAND KARPURAPU\\IdeaProjectss\\basic_selenium_codes\\screenshot/Elements.png");
            FileHandler.copy(tempFile,srcfile);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
