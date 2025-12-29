package playground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class SuggestiveDropdown {
    public static void main(String[] args) throws InterruptedException {
        // Code for suggestive dropdown handling will go here

        System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver-win64\\chromedriver.exe");

        //add browser driver
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Thread.sleep(2000L);

       driver.findElement(By.id("autosuggest")).sendKeys("ind");
       Thread.sleep(2000L);
       List<WebElement> options=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
       for (WebElement option:options){
           if (option.getText().equalsIgnoreCase("India")){
               option.click();
               break;
           }
       }

    }
}
