package ua.kpi.tzyapz.staynow.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("UI: вхід до адмінпанелі")
class AdminLoginUiTest extends UiTestBase {

    private void login(String password) {
        driver.get(BASE_URL + "/admin");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("doLogin")).click();
    }

    @Test
    @DisplayName("TC-017 (F-80): вхід admin / password відкриває розділ номерів")
    void validLoginOpensRooms() {
        login("password");
        wait.until(ExpectedConditions.urlContains("/admin/rooms"));
        assertAll(
                () -> assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("createRoom"))).isDisplayed()),
                () -> assertTrue(driver.findElement(By.xpath("//button[normalize-space()='Logout']")).isDisplayed()));
    }

    @Test
    @DisplayName("TC-018 (F-80, GUI-70): неправильний пароль — поля позначено помилковими, доступу немає")
    void wrongPasswordDeniesAccess() {
        login("wrongpass1");
        // Синхронізація: сторінка відреагувала на Login (з'явився блок повідомлення або стан invalid)
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert")),
                ExpectedConditions.presenceOfElementLocated(By.cssSelector(".is-invalid, [aria-invalid='true']"))));
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        // Очікуваний результат TC-018, крок 3: поля позначено як помилкові (GUI-70).
        // На demo падає: стан помилки полів відсутній — BUG-006 (issue #6).
        assertAll(
                () -> assertTrue(isMarkedInvalid(username), "Username не позначено як помилкове"),
                () -> assertTrue(isMarkedInvalid(password), "Password не позначено як помилкове"));
        driver.get(BASE_URL + "/admin/rooms");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("doLogin")));
        assertAll(
                () -> assertTrue(driver.getCurrentUrl().endsWith("/admin"), driver.getCurrentUrl()),
                () -> assertEquals(0, driver.findElements(By.id("createRoom")).size()));
    }

    private static boolean isMarkedInvalid(WebElement field) {
        String cls = field.getAttribute("class");
        return (cls != null && cls.contains("is-invalid")) || "true".equals(field.getAttribute("aria-invalid"));
    }
}
