package Tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.*;

public class AlertTests {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void javascriptAlert() {
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = driver.switchTo().alert();
        alert.accept();

        assertEquals("You successfully clicked an alert",
                driver.findElement(By.id("result")).getText());
    }

    @Test
    void confirmAccept() {
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        driver.switchTo().alert().accept();

        assertEquals("You clicked: Ok",
                driver.findElement(By.id("result")).getText());
    }

    @Test
    void confirmDismiss() {
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        driver.switchTo().alert().dismiss();

        assertEquals("You clicked: Cancel",
                driver.findElement(By.id("result")).getText());
    }

    @Test
    void javascriptPrompt() {
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = driver.switchTo().alert();
        alert.sendKeys("Hello");
        alert.accept();

        assertEquals("You entered: Hello",
                driver.findElement(By.id("result")).getText());
    }
}
