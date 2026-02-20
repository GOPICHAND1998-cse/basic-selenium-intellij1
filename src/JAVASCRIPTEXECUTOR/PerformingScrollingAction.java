package JAVASCRIPTEXECUTOR;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PerformingScrollingAction {
    public static void main(String[] args)
    {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://shoppersstack.com/");
            JavascriptExecutor executor=(JavascriptExecutor)driver;

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
