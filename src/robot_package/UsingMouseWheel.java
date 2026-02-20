package robot_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import java.awt.*;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeDriver;
public class UsingMouseWheel {
    public static void main(String[] args) {
        try {
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
            driver.get("https://www.ajio.com/");
           // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           Thread.sleep(1000);
            Robot rb=new Robot();
            rb.mouseWheel(100);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}