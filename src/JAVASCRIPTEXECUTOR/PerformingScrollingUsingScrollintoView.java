package JAVASCRIPTEXECUTOR;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class PerformingScrollingUsingScrollintoView {
    public static void main()
    {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.flipkart.com/");
            //WebElement FlipkartHeading=driver.findElement(By.xpath(""));
            //driver.get("https://shoppersstack.com/");
            //WebElement FlipkartHeading= driver.findElement(By.xpath("//div[@class='footer_upperLeft__rlLIn']"));
            WebElement FlipkartHeading=driver.findElement(By.xpath("//h1[contains(text(),\\\"Flipkart: India's Ultimate One-Stop Online Shopping Destination\\)]"));
            Thread.sleep(2000);
            JavascriptExecutor executor=(JavascriptExecutor) driver;
            //executor.executeScript("arguments[0].scrollIntoView(false)",FlipkartHeading);
            executor.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'start'});",FlipkartHeading);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

}
