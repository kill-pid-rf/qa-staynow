# Протокол запуску юніт-тестів (спринт 4, модуль v1)

**Дата:** 06.12.2026. **Команда:** `mvn clean test`. **JDK:** OpenJDK 21 (сумісний з цільовим 17). **Maven:** 3.9.11. Звіти Surefire — у [surefire-v1/](surefire-v1/).

```
Tests run: 54, Failures: 7, Errors: 0, Skipped: 0
```

54 — кількість запусків з урахуванням усіх рядків параметризованих тестів (21 тест-метод).

| Тест-клас | Запусків | Failures | Дефекти |
|---|---|---|---|
| PriceCalculatorTest | 23 | 3 | BUG-013 (пʼятниця, неділя), BUG-014 |
| BookingValidatorTest | 18 | 2 | BUG-011, BUG-012 |
| AvailabilityTest | 11 | 2 | BUG-015, BUG-016 |
| ExampleTest | 2 | 0 | — |

Усі 7 падінь відповідають зареєстрованим дефектам модуля ([module-defects.md](module-defects.md)); падінь через помилки тестів немає.

UI-тести (`@Tag("ui")`) за замовчуванням вимкнені; запуск: `mvn test -DexcludedGroups=none -Dtest='*UiTest'`.

## Прогін UI-тестів WebDriver

**Дата:** 10.12.2026. **Виконавець:** Панасенко Антон. **Середовище:** macOS 26.7 (arm64), Google Chrome 160.0.8195.19, Selenium 4.21.0, JDK 27 (release 17), Maven 3.10.2; demo https://automationintesting.online; headless, 1440×900.

| Тест-клас | Запусків | Failures | Errors |
|---|---|---|---|
| HomePageUiTest | 2 | 0 | 0 |
| ContactFormUiTest | 2 | 0 | 0 |
| AdminLoginUiTest | 2 | 0 | 0 |
| **Разом** | **6** | **0** | **0** |

Перший прогін: 3 з 6 з помилкою `ElementClickInterceptedException` (кнопки «Check Availability» і «Submit» перекривались іншим елементом сторінки) і `TimeoutException` у TC-005 (поле дати React-datepicker не очищалося `clear()`). Це помилки тестів, а не продукту: у ручному прогоні спринту 3 TC-005 і TC-012 пройшли, а TC-013 упав лише через розташування помилки (BUG-005), сама помилка довжини показувалась. Виправлення: метод `UiTestBase.scrollAndClick` (прокручування в центр, за перекриття — клік через JavaScript) і `HomePageUiTest.typeDate` (стирання значення клавішами, закриття календаря Escape). Повторний прогін — 6 з 6 пройшли.

## Повторний прогін UI-тестів після рев'ю

**Дата:** 13.12.2026. **Виконавець:** Панасенко Антон. **Команда:** `mvn test -DexcludedGroups=none -Dtest='*UiTest'`. Demo https://automationintesting.online.

Перевірки TC-013 і TC-018 доповнено тими частинами очікуваного результату, через які ці кейси впали в ручному прогоні спринта 3 (див. [ui-scenarios.md](ui-scenarios.md)).

```
Tests run: 6, Failures: 2, Errors: 0, Skipped: 0
```

| Тест | Результат | Дефект |
|---|---|---|
| ContactFormUiTest.shortSubjectIsRejected (TC-013) | failed: «Помилка має бути над кнопкою Submit: y(alert)=3204, y(Submit)=3142» | BUG-005 (#5) |
| AdminLoginUiTest.wrongPasswordDeniesAccess (TC-018) | failed: «Username не позначено як помилкове», «Password не позначено як помилкове» | BUG-006 (#6) |
| Решта 4 тести | passed | — |

Обидва падіння — дефекти продукту, а не тестів: вони збігаються з фактичним результатом ручного прогону спринта 3.
