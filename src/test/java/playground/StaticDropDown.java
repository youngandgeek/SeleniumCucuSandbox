package playground;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class StaticDropDown {
    public static void main(String[] args) {
        // Code for static dropdown handling will go here

        System.setProperty("webdriver.chrome.driver","C:\\Drivers\\chromedriver-win64\\chromedriver.exe");

        //add browser driver
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement CurrencyList=driver.findElement(By.id(("ctl00_mainContent_DropDownListCurrency")));
        Select currency=new Select(CurrencyList);
        currency.selectByIndex(3);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
       System.out.println(currency.getFirstSelectedOption().getText());
        currency.selectByVisibleText("INR");
        System.out.println(currency.getFirstSelectedOption().getText());


    }
}
