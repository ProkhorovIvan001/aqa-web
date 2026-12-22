import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderCardTest {

    @Test
    void shouldSubmitOrderSuccessfully() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        try {
            driver.get("http://localhost:9999");

            driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Иван Петров");
            driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("+79999999999");
            driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
            driver.findElement(By.cssSelector("button[role='button']")).click();

            boolean success = driver.findElement(By.cssSelector("[data-test-id='order-success']")).isDisplayed();
            assertTrue(success, "Должно появиться сообщение об успешной отправке заявки");
        } finally {
            driver.quit();
        }
    }
}