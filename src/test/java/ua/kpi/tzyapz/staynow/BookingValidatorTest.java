package ua.kpi.tzyapz.staynow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Юніт-тести BookingValidator за вимогами BL-10, BL-20 (SRS 1.1). */
@DisplayName("BookingValidator — дати, ночі, гості, email, телефон")
class BookingValidatorTest {

    private static final LocalDate TODAY = LocalDate.of(2027, 3, 1);
    private BookingValidator validator;

    @BeforeEach
    void setUp() {
        validator = new BookingValidator();
    }

    @ParameterizedTest(name = "{0} ночей → допустимо: {1}")
    @CsvSource({"1, true", "2, true", "29, true", "30, true", "31, false"})
    @DisplayName("BL-10: кількість ночей від 1 до 30 включно")
    void nightsRange(int nights, boolean valid) {
        LocalDate in = TODAY.plusDays(10);
        List<BookingError> errors = validator.validate(in, in.plusDays(nights), 2, 2, TODAY);
        // 30 ночей на v1 — дефект модуля: див. звіт «BL-10: 30 ночей відхиляються» у трекері
        assertEquals(valid, !errors.contains(BookingError.NIGHTS_OUT_OF_RANGE), "отримано " + errors);
    }

    @Test
    @DisplayName("BL-10: виїзд у день заїзду — лише помилка порядку дат, без помилки кількості ночей")
    void sameDayCheckOut() {
        LocalDate in = TODAY.plusDays(10);
        List<BookingError> errors = validator.validate(in, in, 1, 2, TODAY);
        assertEquals(List.of(BookingError.CHECK_OUT_NOT_AFTER_CHECK_IN), errors);
    }

    @Test
    @DisplayName("BL-10: заїзд учора з виїздом у майбутньому — помилка «дата заїзду в минулому»")
    void checkInYesterdayIsRejected() {
        List<BookingError> errors = validator.validate(TODAY.minusDays(1), TODAY.plusDays(2), 1, 2, TODAY);
        // Дефект модуля v1: перевіряється дата виїзду, а не заїзду — див. звіт у трекері
        assertTrue(errors.contains(BookingError.CHECK_IN_IN_PAST), "отримано " + errors);
    }

    @Test
    @DisplayName("BL-10: заїзд сьогодні допустимий")
    void checkInTodayIsAllowed() {
        assertTrue(validator.validate(TODAY, TODAY.plusDays(1), 1, 2, TODAY).isEmpty());
    }

    @ParameterizedTest(name = "гостей {0} при місткості 3 → допустимо: {1}")
    @CsvSource({"0, false", "1, true", "3, true", "4, false"})
    @DisplayName("BL-10: кількість гостей від 1 до місткості")
    void guestsRange(int guests, boolean valid) {
        LocalDate in = TODAY.plusDays(5);
        List<BookingError> errors = validator.validate(in, in.plusDays(2), guests, 3, TODAY);
        assertEquals(valid, !errors.contains(BookingError.GUESTS_OUT_OF_RANGE), "отримано " + errors);
    }

    @ParameterizedTest(name = "«{0}» — некоректний телефон")
    @ValueSource(strings = {"+38050123456", "+3805012345678", "380501234567", "+380 50 123 45 67", "+38050123456a"})
    @DisplayName("BL-20: телефон лише «+380» і рівно 9 цифр — некоректні варіанти")
    void invalidPhones(String phone) {
        assertFalse(validator.isValidPhone(phone));
    }

    @Test
    @DisplayName("BL-20: коректні email і телефон приймаються, некоректні дають INVALID_EMAIL та INVALID_PHONE")
    void contactValidation() {
        LocalDate in = TODAY.plusDays(5);
        List<BookingError> bad = validator.validate(in, in.plusDays(2), 1, 2, TODAY, "guest@example", "0501234567");
        assertAll(
                () -> assertTrue(validator.isValidEmail("guest@example.com")),
                () -> assertTrue(validator.isValidPhone("+380501234567")),
                () -> assertFalse(validator.isValidEmail("guestexample.com")),
                () -> assertEquals(List.of(BookingError.INVALID_EMAIL, BookingError.INVALID_PHONE), bad)
        );
    }
}
