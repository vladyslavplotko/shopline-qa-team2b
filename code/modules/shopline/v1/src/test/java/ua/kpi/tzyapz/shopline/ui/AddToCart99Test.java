package ua.kpi.tzyapz.shopline.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
@DisplayName("TC-012 (qty=99) / F-90: Додавання максимальної допустимої кількості товару (99)")
public class AddToCart99Test {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By cartRowLocator = By.xpath(
            "//tr[.//*[contains(normalize-space(.),'Bolt Cutters')]]"
    );

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    @DisplayName("TC-014: Зміна кількості товару в кошику")
    void changeProductQuantityInCart() {
        driver.get("https://practicesoftwaretesting.com");

        WebElement product = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[starts-with(@data-test,'product-') and contains(.,'Bolt Cutters')]")
                )
        );
        product.click();

        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='product-name']")
                )
        );

        assertEquals("Bolt Cutters", productName.getText().trim());

        WebElement productPrice = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='unit-price']")
                )
        );

        assertEquals(
                "48.41",
                productPrice.getText().replaceAll("[^0-9.]", "").trim()
        );

        WebElement quantityField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='quantity']")
                )
        );

        quantityField.clear();
        quantityField.sendKeys("1");

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-test='add-to-cart']")
                )
        ).click();

        // Очікуємо, поки кількість товарів у кошику оновиться до 1
        wait.until(
                ExpectedConditions.textToBe(
                        By.cssSelector("[data-test='cart-quantity']"),
                        "1"
                )
        );

        // Переходимо до кошика
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("[data-test='nav-cart']")
                )
        ).click();

        // Перевіряємо перехід на checkout
        wait.until(
                ExpectedConditions.urlContains("/checkout")
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartRowLocator)
        );

        WebElement cartQuantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='product-quantity']")
                )
        );

        cartQuantity.clear();
        cartQuantity.sendKeys("3");
        cartQuantity.sendKeys(Keys.TAB);

        wait.until(d -> {
            WebElement row = d.findElement(cartRowLocator);

            String quantity = row.findElement(
                    By.cssSelector("[data-test='product-quantity']")
            ).getAttribute("value");

            String linePrice = row.findElement(
                    By.cssSelector("[data-test='line-price']")
            ).getText();

            return "3".equals(quantity) && linePrice.contains("145.23");
        });

        wait.until(d ->
                d.findElement(By.cssSelector("[data-test='cart-total']"))
                        .getText().contains("145.23")
        );

        WebElement updatedRow = driver.findElement(cartRowLocator);

        assertEquals(
                "145.23",
                updatedRow.findElement(
                        By.cssSelector("[data-test='line-price']")
                ).getText().replaceAll("[^0-9.]", "").trim()
        );

        assertEquals(
                "145.23",
                driver.findElement(
                        By.cssSelector("[data-test='cart-total']")
                ).getText().replaceAll("[^0-9.]", "").trim()
        );

        // Видаляємо товар
        By deleteButtonLocator = By.xpath(
                "//tr[.//*[contains(normalize-space(.),'Bolt Cutters')]]//a[contains(@class,'btn-danger')]"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(deleteButtonLocator)
        ).click();

        WebElement emptyCartMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'The cart is empty. Nothing to display.')]")
                )
        );

        assertEquals(
                "The cart is empty. Nothing to display.",
                emptyCartMessage.getText().trim()
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}