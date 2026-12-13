package ua.kpi.tzyapz.staynow.ui;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("UI: контактна форма")
class ContactFormUiTest extends UiTestBase {

    private void fillContactForm(String phone, String subject, String message) {
        driver.get(BASE_URL + "/");
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        name.sendKeys("Oksana Test");
        driver.findElement(By.id("email")).sendKeys("oksana.test@example.com");
        driver.findElement(By.id("phone")).sendKeys(phone);
        driver.findElement(By.id("subject")).sendKeys(subject);
        driver.findElement(By.id("description")).sendKeys(message);
        scrollAndClick(By.xpath("//button[normalize-space()='Submit']"));
    }

    @Test
    @DisplayName("TC-012 (F-70): мінімальні допустимі довжини — подяка з іменем і темою")
    void minimalValidLengthsShowThanks() {
        fillContactForm("38050123456", "Hello", "Test message 20 chr.");
        WebElement thanks = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Thanks for getting in touch')]")));
        String section = driver.findElement(By.id("contact")).getText();
        assertAll(
                () -> assertTrue(thanks.getText().contains("Oksana Test")),
                () -> assertTrue(section.contains("Hello")));
    }

    @Test
    @DisplayName("TC-013 (F-70, GUI-60): тема 4 символи — помилка довжини над кнопкою Submit, подяки немає")
    void shortSubjectIsRejected() {
        fillContactForm("38050123456", "Hell", "Booking question for summer.");
        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#contact .alert")));
        WebElement submit = driver.findElement(By.xpath("//button[normalize-space()='Submit']"));
        assertAll(
                () -> assertTrue(alert.getText().contains("Subject must be between 5 and 100 characters")),
                () -> assertTrue(driver.findElements(
                        By.xpath("//*[contains(text(),'Thanks for getting in touch')]")).isEmpty()),
                // Очікуваний результат TC-013: помилка над кнопкою Submit (F-70, GUI-60).
                // На demo падає: блок помилки під кнопкою — BUG-005 (issue #5).
                () -> assertTrue(alert.getLocation().getY() < submit.getLocation().getY(),
                        "Помилка має бути над кнопкою Submit: y(alert)=" + alert.getLocation().getY()
                                + ", y(Submit)=" + submit.getLocation().getY()));
    }
}
