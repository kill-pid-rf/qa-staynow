# Нові дефекти спринта 5 (регресія v2)

Формат — як у [звітах спринта 3](../sprint3/bug-reports.md). Заголовок регресійного дефекту містить «регресія v2».

## BUG-017

**Заголовок:** [регресія v2] seasonFactor повертає 1.00 для листопада замість коефіцієнта низького сезону 0.80
**Severity:** Major  **Priority:** P2
**Linked:** тест `PriceCalculatorTest#seasonFactorOnBoundaries[14]` (2027-11-01) і `[15]` (2027-11-30); requirement BL-40 (SRS 1.1); результат тих самих тестів на v1 — passed

### Description
BL-40 (SRS 1.1): низький сезон — лютий, березень, листопад, коефіцієнт 0,80. У v2 листопад вилучено з низького сезону (`LOW_SEASON_MONTHS = {FEBRUARY, MARCH}`), тому для всіх ночей листопада рахується 1,00. На v1 ці тести проходили: дефекту в листопаді не було, його внесли під час доопрацювань v2 — це регресія. Severity Major: гість у листопаді платить на 25 % більше за ціну, встановлену готелем, помилка грошова і масова. Priority P2: не блокує бронювання, але має бути виправлена до випуску.

### Steps to reproduce
1. `git clone https://github.com/kill-pid-rf/qa-staynow` і `cd qa-staynow`
2. `mvn clean test -Pv2`
3. Відкрити `target/surefire-reports/ua.kpi.tzyapz.staynow.PriceCalculatorTest.txt`, знайти `seasonFactorOnBoundaries`.

### Actual result
`для 2027-11-01 отримано 1.00 ==> expected: <0> but was: <-1>`; те саме для 2027-11-30 (коефіцієнт 1.00).

### Expected result
`seasonFactor(2027-11-01)` і `seasonFactor(2027-11-30)` = 0.80.

### Environment
Модуль staynow-module 2.0.0 (`code/v2`), JDK 21.0.13, Maven 3.9.11, Linux; 12.12.2026. Прогін виконав ІІ-асистент Claude.

### Result on v1
`mvn clean test` (модуль v1) — обидва тести passed; звіт: `docs/sprint5/surefire-v1/TEST-ua.kpi.tzyapz.staynow.PriceCalculatorTest.xml`.
