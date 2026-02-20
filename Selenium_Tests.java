import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium_Tests {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver","C:/Users/PRABALJEET/Desktop/All Desktop/Selenium Setup/chromedriver-win64/chromedriver-win64/chromedriver.exe");
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.youtube.com");
        driver.findElement(By.xpath("//*[@name='search_query']")).sendKeys("Latest Punjabi Songs 2026");
        driver.findElement(By.xpath("//button[@title='Search']")).click();
        driver.manage().window().fullscreen();
        driver.quit();
    }
}
