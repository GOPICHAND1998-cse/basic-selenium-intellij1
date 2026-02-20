package dropdown_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class FaceBookDOBDropDown {
    public static void main(String[] args) {
        try
        {
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.facebook.com/");
            Actions action=new Actions(driver);
            action.click(driver.findElement(By.xpath("//a[starts-with(@id,'u_0_0_')]"))).perform();
            Select day = new Select(driver.findElement(By.xpath("//select[@aria-label='Day']")));
            day.selectByIndex(17);
            Select month = new Select(driver.findElement(By.xpath("//select[@aria-label='Month']")));
            month.selectByValue("4");
            Select year = new Select(driver.findElement(By.xpath("//select[@aria-label='Year']")));
            year.selectByVisibleText("1998");

        } catch (Exception e) {
             e.printStackTrace();
        }
    }
}
