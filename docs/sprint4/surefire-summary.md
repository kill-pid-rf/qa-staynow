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

UI-тести (`@Tag("ui")`) за замовчуванням вимкнені; запуск: `mvn test -DexcludedGroups=none`. Результат UI-прогону додається окремим розділом після запуску на машині з Chrome.
