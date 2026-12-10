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
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Юніт-тести PriceCalculator за вимогами BL-30, BL-40, BL-50 (SRS 1.1). */
@DisplayName("PriceCalculator — сезони, вихідні ночі, підсумок")
class PriceCalculatorTest {

    private PriceCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new PriceCalculator();
    }

    @ParameterizedTest(name = "{0} → {1}")
    @CsvSource({
            "2027-05-31, 1.00", "2027-06-01, 1.30", "2027-08-31, 1.30", "2027-09-01, 1.00",
            "2027-12-19, 1.00", "2027-12-20, 1.30", "2028-01-10, 1.30", "2028-01-11, 1.00",
            "2027-01-31, 1.00", "2027-02-01, 0.80", "2027-03-31, 0.80", "2027-04-01, 1.00",
            "2027-10-31, 1.00", "2027-11-01, 0.80", "2027-11-30, 0.80"
    })
    @DisplayName("BL-40: сезонний коефіцієнт на межах сезонів")
    void seasonFactorOnBoundaries(LocalDate night, BigDecimal expected) {
        // Arrange — дані в CsvSource; Act
        BigDecimal factor = calc.seasonFactor(night);
        // Assert
        assertEquals(0, expected.compareTo(factor), "для " + night + " отримано " + factor);
    }

    @ParameterizedTest(name = "{0} ({1}) → {2}")
    @CsvSource({
            "2027-10-07, четвер, false",
            "2027-10-08, пʼятниця, true",
            "2027-10-09, субота, true",
            "2027-10-10, неділя, false"
    })
    @DisplayName("BL-30: вихідна ніч — та, що починається у пʼятницю або суботу")
    void weekendNightIsFridayOrSaturday(LocalDate night, String dayName, boolean expected) {
        // Дефект модуля v1: див. звіт про дефект «BL-30: isWeekendNight» у трекері (мітка module)
        assertEquals(expected, calc.isWeekendNight(night), dayName + " " + night);
    }

    @Test
    @DisplayName("BL-50: вартість ночі округлюється HALF_UP — 33.33 × 1.30 = 43.329 → 43.33")
    void nightPriceRoundsHalfUp() {
        // Arrange: середа в липні 2027 — високий сезон, будня ніч
        BigDecimal base = new BigDecimal("33.33");
        LocalDate night = LocalDate.of(2027, 7, 7);
        // Act
        BigDecimal price = calc.nightPrice(base, night);
        // Assert — дефект модуля v1: див. звіт «BL-50: округлення nightPrice» у трекері
        assertEquals(new BigDecimal("43.33"), price);
    }

    @Test
    @DisplayName("BL-50: 6 ночей (нд–пт) без знижки — 5 × 100 + 1 × 115 = 615.00")
    void sixNightsWithoutDiscount() {
        BigDecimal total = calc.total(new BigDecimal("100"),
                LocalDate.of(2027, 10, 3), LocalDate.of(2027, 10, 9));
        assertEquals(new BigDecimal("615.00"), total);
    }

    @Test
    @DisplayName("BL-50: 7 ночей (пн–нд) зі знижкою 10 % — (5 × 100 + 2 × 115) × 0.90 = 657.00")
    void sevenNightsWithLongStayDiscount() {
        BigDecimal total = calc.total(new BigDecimal("100"),
                LocalDate.of(2027, 10, 4), LocalDate.of(2027, 10, 11));
        assertEquals(new BigDecimal("657.00"), total);
    }

    @Test
    @DisplayName("BL-50: недодатний тариф або виїзд не пізніше заїзду — IllegalArgumentException")
    void invalidInputThrows() {
        LocalDate in = LocalDate.of(2027, 10, 4);
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calc.total(BigDecimal.ZERO, in, in.plusDays(2))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calc.total(new BigDecimal("-1"), in, in.plusDays(2))),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calc.total(new BigDecimal("100"), in, in)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calc.total(new BigDecimal("100"), in, in.minusDays(1)))
        );
    }
}
