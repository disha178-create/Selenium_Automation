package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void main1() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://google.com/");

        System.out.println("Google URL Opened Successfully");

       // driver.quit();
    }
}