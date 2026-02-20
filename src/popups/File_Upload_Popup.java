package popups;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class File_Upload_Popup {
    public static void main(String[] args)
    {
        try
        {
            ChromeOptions opt=new ChromeOptions();
            opt.addArguments("--disbale-notifications");
            WebDriver driver=new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("");
            Thread.sleep(2000);


        } catch (Exception e) {
             e.printStackTrace();
        }
    }



}
