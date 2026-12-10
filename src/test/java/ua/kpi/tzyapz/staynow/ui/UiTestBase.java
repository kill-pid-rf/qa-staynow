package ua.kpi.tzyapz.staynow.ui;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Спільне налаштування WebDriver: headless Chrome, явні очікування, новий браузер на кожен тест. */
@Tag("ui")
abstract class UiTestBase {

    /** Базова адреса demo; для резервного стенда: -Dbase.url=http://localhost:8080 */
    protected static final String BASE_URL =
            System.getProperty("base.url", "https://automationintesting.online");

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (!Boolean.getBoolean("headed")) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,900", "--lang=en-GB");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
