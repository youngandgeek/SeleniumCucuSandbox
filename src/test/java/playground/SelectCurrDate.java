package playground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectCurrDate {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver-win64\\chromedriver.exe");

        //add browser driver
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Thread.sleep(2000L);

        driver.findElement(By.cssSelector("#ctl00_mainContent_rbtnl_Trip_1")).click();
        Thread.sleep(1000L);
 driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();

 driver.findElement(By.xpath("//a[@value='BLR']")).click();
 Thread.sleep(2000);

 driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
 Thread.sleep(1000L);
 driver.findElement(By.cssSelector("//a[@class='ui-state-default.ui-state-active']")).click();
    }
}
