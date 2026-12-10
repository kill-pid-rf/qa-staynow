package ua.kpi.tzyapz.staynow.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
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
    @DisplayName("TC-018 (F-80): неправильний пароль — доступу немає, показано «Invalid credentials»")
    void wrongPasswordDeniesAccess() {
        login("wrongpass1");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Invalid credentials')]")));
        driver.get(BASE_URL + "/admin/rooms");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("doLogin")));
        assertAll(
                () -> assertTrue(driver.getCurrentUrl().endsWith("/admin"), driver.getCurrentUrl()),
                () -> assertEquals(0, driver.findElements(By.id("createRoom")).size()));
    }
}
