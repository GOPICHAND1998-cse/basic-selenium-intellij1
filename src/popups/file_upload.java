package popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class file_upload{
    public static void main(String[] args)
    {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://the-internet.herokuapp.com/upload");
            Thread.sleep(2000);
            driver.findElement(By.xpath("//input[@id='file-upload']"))
                    .sendKeys();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
