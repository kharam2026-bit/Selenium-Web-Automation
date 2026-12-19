package Tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import static org.junit.jupiter.api.Assertions.*;

public class CheckboxDropdownTests {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @Test
    void checkFirstCheckbox() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox = driver.findElements(By.cssSelector("input[type='checkbox']")).get(0);

        checkbox.click();

        assertTrue(checkbox.isSelected());
    }

    @Test
    void uncheckSecondCheckbox() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox = driver.findElements(By.cssSelector("input[type='checkbox']")).get(1);

        checkbox.click();

        assertFalse(checkbox.isSelected());
    }

    @Test
    void selectOptionOne() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        dropdown.selectByVisibleText("Option 1");

        assertEquals("Option 1", dropdown.getFirstSelectedOption().getText());
    }

    @Test
    void selectOptionTwo() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        dropdown.selectByVisibleText("Option 2");

        assertEquals("Option 2", dropdown.getFirstSelectedOption().getText());
    }
}
