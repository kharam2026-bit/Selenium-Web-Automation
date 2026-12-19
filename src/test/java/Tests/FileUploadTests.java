package Tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

public class FileUploadTests {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/upload");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    void uploadFile(String fileName) throws Exception {

        Path file = Files.createTempFile("test-", fileName);

        Files.writeString(file, "Test file content");

        driver.findElement(By.id("file-upload"))
              .sendKeys(file.toAbsolutePath().toString());

        driver.findElement(By.id("file-submit")).click();

        assertEquals("File Uploaded!",
                driver.findElement(By.tagName("h3")).getText());

        assertEquals(file.getFileName().toString(),
                driver.findElement(By.id("uploaded-files")).getText());

        Files.deleteIfExists(file);
    }

    @Test
    void uploadTextFile() throws Exception {
        uploadFile(".txt");
    }

    @Test
    void uploadCsvFile() throws Exception {
        uploadFile(".csv");
    }

    @Test
    void uploadJsonFile() throws Exception {
        uploadFile(".json");
    }

    @Test
    void uploadXmlFile() throws Exception {
        uploadFile(".xml");
    }
}
