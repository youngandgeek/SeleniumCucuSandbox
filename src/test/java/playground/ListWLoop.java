package playground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ListWLoop {
    public static void main(String[] args) throws InterruptedException {
        // Code for list with loop handling will go here

        System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver-win64\\chromedriver.exe");

        //add browser driver
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Thread.sleep(2000L);

       driver.findElement(By.id("divpaxinfo"));
       Thread.sleep(2000L);
         for (int i=1;i<4;i++){
                driver.findElement(By.id("hrefIncAdt")).click();
         }
         Thread.sleep(1000L);
         driver.findElement(By.id("btnclosepaxoption")).click();

    }
}
