package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    protected WebDriver driver;

    public void setup() {
        driver = new ChromeDriver();   
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    public void tearDown() {
        driver.quit();
    }
}