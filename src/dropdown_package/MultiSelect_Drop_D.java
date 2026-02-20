package dropdown_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

//handling multiselectdropdown
public class MultiSelect_Drop_D {
    public static void main(String[]args)
    {
       try
       {
           WebDriver driver=new ChromeDriver();
           driver.manage().window().maximize();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           driver.get("https://techcanvass.com/Examples/multi-select.html?srsltid=AfmBOoqC5W2YBTCv07DOSHNp3PhfpMBkO_Zq2JiGarJyDob--zNGgK0v");
           Select multiSelect = new Select(driver.findElement(By.xpath("//select[@id='multiselect']")));
           if(multiSelect.isMultiple())
           {
               multiSelect.selectByVisibleText("value");
               multiSelect.selectByVisibleText("Audi");
               List<WebElement>allOptions = multiSelect.getOptions();
               for (WebElement option:allOptions)
               {
                   if(option.getText().equals("volvo") || option.getText().equals("Audi"))
                   {
                       option.click();
                   }
               }
               for(int i=0;i<=allOptions.size();i++)
               {
                   if(i%2 ==0)
                   {
                       allOptions.get(i).click();
                   }
               }
           }
    } catch (Exception e) {
            e.printStackTrace();
       }
    }
}
