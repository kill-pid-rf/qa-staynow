# Спринт 4 — Автоматизація: JUnit 5 і Selenium WebDriver

**Команда:** sudo rm -RF. **Продукт:** П4 «СтейНау». **Інкремент:** Досьє якості v4.

## Норматив (команда з 3 осіб)

| Норматив | План | Факт |
|---|---|---|
| Юніт-тестів JUnit 5 | ≥12 | 19 |
| Юніт-тестів на учасника (за комітами) | ≥3 | по 6–7: PriceCalculatorTest, BookingValidatorTest, AvailabilityTest |
| UI-сценаріїв WebDriver | ≥4 | 6 |
| Дефектів модуля з 6 закладених | ≥3 | 6 |
| Сценаріїв Selenium IDE | 1–2 | 1 записаний (TC-005, 13.12.2026, Firefox); відтворення 3 сценаріїв падає через несумісність Selenium IDE з Firefox (`initKeyEvent is not a function`); експорт TC-005 у Java JUnit виконано (S4-06) |

## Матеріали

| Артефакт | Посилання |
|---|---|
| Матриця покриття BL | [coverage-matrix.md](coverage-matrix.md) |
| UI-сценарії | [ui-scenarios.md](ui-scenarios.md) |
| Протокол запуску Surefire | [surefire-summary.md](surefire-summary.md), [surefire-v1/](surefire-v1/) |
| Дефекти модуля | [module-defects.md](module-defects.md) |
| Selenium IDE | [../../selenium-ide/](../../selenium-ide/) |
| Код тестів | [../../src/test/java/ua/kpi/tzyapz/staynow/](../../src/test/java/ua/kpi/tzyapz/staynow/) |

## Висновок про стан модуля v1

Модуль не готовий до використання: 6 дефектів у всіх трьох класах, з них 3 дають гостю неправильну суму або хибну відмову (BUG-013, BUG-015, BUG-016), один пропускає бронювання з минулою датою заїзду (BUG-012). Сезонні коефіцієнти, знижка за тривале проживання, перевірка гостей, email і телефону працюють за специфікацією.
