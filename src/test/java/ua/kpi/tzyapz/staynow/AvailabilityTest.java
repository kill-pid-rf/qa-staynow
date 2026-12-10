package ua.kpi.tzyapz.staynow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Юніт-тести Availability за вимогами BL-60, BL-70 (SRS 1.1). */
@DisplayName("Availability — плата за скасування і зайнятість номера")
class AvailabilityTest {

    private static final BigDecimal TOTAL = new BigDecimal("1000.00");
    private static final LocalDate MAY_10 = LocalDate.of(2027, 5, 10);
    private static final LocalDate MAY_12 = LocalDate.of(2027, 5, 12);
    private Availability availability;

    @BeforeEach
    void setUp() {
        availability = new Availability();
    }

    @ParameterizedTest(name = "{0} днів до заїзду → плата {1}")
    @CsvSource({"8, 0.00", "7, 0.00", "6, 500.00", "3, 500.00", "2, 1000.00", "0, 1000.00"})
    @DisplayName("BL-60: плата за скасування на межах 7 і 3 днів")
    void cancellationFeeBoundaries(int days, BigDecimal expectedFee) {
        // 7 днів на v1 — дефект модуля: див. звіт «BL-60: 7 днів — плата 50 %» у трекері
        assertEquals(expectedFee, availability.cancellationFee(TOTAL, days));
    }

    @Test
    @DisplayName("BL-60: refund = total − плата; половина від 100.01 округлюється HALF_UP")
    void refundAndRounding() {
        assertAll(
                () -> assertEquals(new BigDecimal("500.00"), availability.refund(TOTAL, 5)),
                () -> assertEquals(new BigDecimal("1000.00"), availability.refund(TOTAL, 10)),
                () -> assertEquals(new BigDecimal("50.01"), availability.cancellationFee(new BigDecimal("100.01"), 4))
        );
    }

    @Test
    @DisplayName("BL-70: виїзд у день заїзду іншого гостя дозволено (інтервали напіввідкриті)")
    void backToBackStaysAllowed() {
        availability.book("101", MAY_10, MAY_12);
        // Дефект модуля v1: див. звіт «BL-70: суміжні бронювання вважаються перетином» у трекері
        assertAll(
                () -> assertTrue(availability.isAvailable("101", MAY_12, MAY_12.plusDays(2)), "заїзд у день виїзду"),
                () -> assertTrue(availability.isAvailable("101", MAY_10.minusDays(2), MAY_10), "виїзд у день заїзду")
        );
    }

    @Test
    @DisplayName("BL-70: перетин інтервалів — номер зайнятий, book кидає IllegalStateException")
    void overlappingStayRejected() {
        availability.book("101", MAY_10, MAY_12);
        assertAll(
                () -> assertFalse(availability.isAvailable("101", MAY_10.plusDays(1), MAY_12.plusDays(1))),
                () -> assertThrows(IllegalStateException.class,
                        () -> availability.book("101", MAY_10.plusDays(1), MAY_12.plusDays(1)))
        );
    }

    @Test
    @DisplayName("BL-70: бронювання іншого номера не впливає на доступність")
    void otherRoomIsIndependent() {
        availability.book("101", MAY_10, MAY_12);
        assertTrue(availability.isAvailable("102", MAY_10, MAY_12));
    }

    @Test
    @DisplayName("BL-70: виїзд не пізніше заїзду — IllegalArgumentException")
    void invalidIntervalThrows() {
        assertThrows(IllegalArgumentException.class, () -> availability.isAvailable("101", MAY_12, MAY_10));
    }
}
