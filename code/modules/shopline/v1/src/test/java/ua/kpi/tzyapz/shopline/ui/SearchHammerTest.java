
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class SearchHammerTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By searchField =
            By.cssSelector("[data-test='search-query']");

    private final By searchButton =
            By.cssSelector("[data-test='search-submit']");

    private final By searchResetButton =
            By.cssSelector("[data-test='search-reset']");

    private final By productNames =
            By.cssSelector("[data-test='product-name']");

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    @DisplayName("TC-010 / F-60: Пошук товарів Hammer та очищення пошукового поля")
    void searchHammerAndClearSearch() {
        driver.get("https://practicesoftwaretesting.com");

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchField));

        wait.until(d -> !d.findElements(productNames).isEmpty());

        int initialCatalogSize = driver.findElements(productNames).size();

        WebElement field = driver.findElement(searchField);
        field.sendKeys("hammer");

        driver.findElement(searchButton).click();

        wait.until(d -> {
            List<WebElement> names = d.findElements(productNames);

            return !names.isEmpty()
                    && names.stream().allMatch(name ->
                    name.getText().toLowerCase().contains("hammer"));
        });

        List<WebElement> results = driver.findElements(productNames);

        assertFalse(
                results.isEmpty(),
                "Search should return Hammer products"
        );

        for (WebElement product : results) {
            assertTrue(
                    product.getText().toLowerCase().contains("hammer"),
                    "Every search result should contain hammer"
            );
        }

        driver.findElement(searchResetButton).click();

        wait.until(d ->
                d.findElement(searchField).getAttribute("value").isEmpty()
                        && d.findElements(productNames).size() == initialCatalogSize
        );

        assertEquals(
                "",
                driver.findElement(searchField).getAttribute("value"),
                "Search field should be empty after reset"
        );

        assertEquals(
                initialCatalogSize,
                driver.findElements(productNames).size(),
                "Full catalog should be restored after resetting the search"
        );
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
