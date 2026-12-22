import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderCardTest {

    @Test
    void shouldSubmitOrderSuccessfully() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);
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

    @Test
    void shouldShowErrorForInvalidName() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get("http://localhost:9999");

            driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Ivan Petrov");
            driver.findElement(By.cssSelector("input[name='phone']")).sendKeys("+79999999999");
            driver.findElement(By.cssSelector("[data-test-id='agreement']")).click();
            driver.findElement(By.cssSelector("button[role='button']")).click();

            String error = driver.findElement(By.cssSelector("[data-test-id='name'] .input__sub")).getText();
            assertTrue(error.contains("Допустимы только русские буквы"),
                    "Должна появиться ошибка валидации имени");
        } finally {
            driver.quit();
        }
    }
}