package ua.kpi.tzyapz.staynow.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("UI: головна сторінка")
class HomePageUiTest extends UiTestBase {

    @Test
    @DisplayName("TC-001 (F-10): меню головної сторінки і перехід «Admin» на /admin")
    void homePageMenuAndAdminLink() {
        driver.get(BASE_URL + "/");
        WebElement nav = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("nav")));

        // м'які перевірки: всі пункти меню одразу
        String menu = nav.getText();
        assertAll("пункти меню",
                () -> assertTrue(menu.contains("Rooms")),
                () -> assertTrue(menu.contains("Booking")),
                () -> assertTrue(menu.contains("Amenities")),
                () -> assertTrue(menu.contains("Location")),
                () -> assertTrue(menu.contains("Contact")),
                () -> assertTrue(menu.contains("Admin")),
                () -> assertTrue(driver.findElement(By.linkText("Book Now")).isDisplayed()));

        nav.findElement(By.linkText("Admin")).click();
        wait.until(ExpectedConditions.urlContains("/admin"));
        WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("doLogin")));
        assertEquals("Login", loginButton.getText());
    }

    @Test
    @DisplayName("TC-005 (F-30): пошук на 05–07.04.2027 показує номери з датами в посиланнях «Book now»")
    void availabilitySearchPassesDatesToBookNow() {
        driver.get(BASE_URL + "/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".room-card")));
        List<WebElement> dates = driver.findElements(By.cssSelector("#booking input.form-control"));
        dates.get(0).clear();
        dates.get(0).sendKeys("05/04/2027");
        dates.get(1).clear();
        dates.get(1).sendKeys("07/04/2027");
        driver.findElement(By.xpath("//button[normalize-space()='Check Availability']")).click();

        wait.until(ExpectedConditions.attributeContains(
                By.cssSelector(".room-card a.btn"), "href", "checkin=2027-04-05"));
        List<WebElement> links = driver.findElements(By.cssSelector(".room-card a.btn"));
        assertTrue(links.size() >= 1, "немає жодної картки номера");
        for (WebElement link : links) {
            assertTrue(link.getAttribute("href").contains("checkout=2027-04-07"), link.getAttribute("href"));
        }
    }
}
