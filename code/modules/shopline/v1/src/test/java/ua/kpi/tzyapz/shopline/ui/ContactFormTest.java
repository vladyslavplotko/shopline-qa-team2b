
package ua.kpi.tzyapz.shopline.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class ContactFormTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    @DisplayName("TC-018 / F-140: порожня контактна форма не надсилається")
    void emptyForm_showsValidationErrorsAndDoesNotSubmit() {
        driver.get("https://practicesoftwaretesting.com/contact");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("form")
        ));

        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-test='contact-submit']")
                )
        );

        submitButton.click();

        assertTrue(
                driver.getCurrentUrl().contains("/contact"),
                "Користувач має залишитися на сторінці contact"
        );

        assertFalse(
                driver.getPageSource().contains("Message sent successfully"),
                "Порожня форма не повинна надсилатися успішно"
        );

        Map<String, String> validationMessages = new LinkedHashMap<>();
        validationMessages.put("first_name", "First name is required");
        validationMessages.put("last_name", "Last name is required");
        validationMessages.put("email", "Email is required");
        validationMessages.put("subject", "Subject is required");
        validationMessages.put("message", "Message is required");

        Map<String, String> errorSelectors = new LinkedHashMap<>();
        errorSelectors.put("first_name", "[data-test='first-name-error']");
        errorSelectors.put("last_name", "[data-test='last-name-error']");
        errorSelectors.put("email", "[data-test='email-error']");
        errorSelectors.put("subject", "[data-test='subject-error']");
        errorSelectors.put("message", "[data-test='message-error']");

        for (Map.Entry<String, String> entry : validationMessages.entrySet()) {
            String fieldId = entry.getKey();
            String expectedMessage = entry.getValue();
            String errorSelector = errorSelectors.get(fieldId);

            WebElement errorMessage = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(errorSelector)
                    )
            );

            assertTrue(
                    errorMessage.getText().contains(expectedMessage),
                    "Неправильне повідомлення валідації для поля: " + fieldId
            );

            WebElement field = driver.findElement(By.id(fieldId));

            assertTrue(
                    field.getAttribute("class").contains("is-invalid"),
                    "Поле має отримати клас is-invalid: " + fieldId
            );
        }
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
