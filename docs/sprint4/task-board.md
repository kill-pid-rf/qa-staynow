# Таблиця розподілу задач — спринт 4

**Продукт:** «СтейНау». **Команда:** sudo rm -RF. Фактичні години вказали учасники; для решти задач не фіксувались.

| ID | Задача | Роль | Виконавець | Оцінка, год | Факт, год | Статус | Артефакт | Рецензент |
|---|---|---|---|---|---|---|---|---|
| S4-01 | Модуль v1 у репозиторії, pom.xml, збірка Maven | ІТ | Панасенко Антон | 1 |  | готово | [pom.xml](../../pom.xml) | — |
| S4-02 | Юніт-тести BookingValidator (BL-10, BL-20) | ТА | Мозговой Артем | 2 | 2 | готово | [BookingValidatorTest.java](../../src/test/java/ua/kpi/tzyapz/staynow/BookingValidatorTest.java), PR #19 | Панасенко Антон |
| S4-03 | Юніт-тести Availability (BL-60, BL-70) | ІТ | Копєйка Максим | 2 | 1 | готово | [AvailabilityTest.java](../../src/test/java/ua/kpi/tzyapz/staynow/AvailabilityTest.java), PR #17 | Панасенко Антон |
| S4-04 | Юніт-тести PriceCalculator (BL-30, BL-40, BL-50) | КТ | Панасенко Антон | 2 |  | готово | [PriceCalculatorTest.java](../../src/test/java/ua/kpi/tzyapz/staynow/PriceCalculatorTest.java) | Мозговой Артем (PR #22) |
| S4-05 | UI-тести WebDriver, виправлення, прогін 6/6 | ІТ | Панасенко Антон | 3 |  | готово | [ui/](../../src/test/java/ua/kpi/tzyapz/staynow/ui/) | Мозговой Артем (PR #22: ContactFormUiTest, AdminLoginUiTest) |
| S4-06 | Сценарії Selenium IDE | ІТ | Панасенко Антон | 1 |  | частково: 13.12.2026 записано TC-005 у Firefox, експорт у JUnit виконано; відтворення падає (несумісність IDE з Firefox) | [ui-scenarios.md](ui-scenarios.md), [selenium-ide/](../../selenium-ide/) | — |
| S4-07 | Дефекти модуля BUG-011…016 в Issues | ІТ | Панасенко Антон | 1 |  | готово | [module-defects.md](module-defects.md), Issues | — |
| S4-08 | Прогін `mvn clean test` (54 / 7 failures), звіти Surefire v1 | ІТ | Панасенко Антон | 0,5 |  | готово | [surefire-summary.md](surefire-summary.md), [surefire-v1/](surefire-v1/) | — |
| S4-09 | Досьє v4, матриця покриття, README | КТ | Панасенко Антон | 1 |  | готово | [README](README.md), [coverage-matrix.md](coverage-matrix.md) | — |
| S4-10 | Ретроспектива, протокол | СМ | Панасенко Антон | 0,5 |  | готово | [retro.md](retro.md) | — |
