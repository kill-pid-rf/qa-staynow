# Матриця покриття BL-вимог юніт-тестами (спринт 4)

Модуль: `ua.kpi.tzyapz.staynow` v1.0.0. Джерело очікуваних значень — розділ BL [SRS 1.1](../sprint2/SRS-1.1.md). Параметризований метод рахується як один тест. Стовпець «Рецензент» заповнює колега, що переглянув тест-клас за чек-листом 5.3.

| BL | Правило | Тест-клас | Тест-метод | Межі / дані | Результат на v1 | Дефект | Рецензент |
|---|---|---|---|---|---|---|---|
| BL-10 | Ночей від 1 до 30 включно | BookingValidatorTest | nightsRange | 1, 2, 29, 30, 31 | failed (30) | BUG-011 | Панасенко Антон (PR #19) |
| BL-10 | Виїзд не раніше заїзду, без зайвої помилки ночей | BookingValidatorTest | sameDayCheckOut | checkIn = checkOut | passed | | Панасенко Антон (PR #19) |
| BL-10 | Заїзд не раніше today | BookingValidatorTest | checkInYesterdayIsRejected | today − 1 | failed | BUG-012 | Панасенко Антон (PR #19) |
| BL-10 | Заїзд сьогодні допустимий | BookingValidatorTest | checkInTodayIsAllowed | today | passed | | Панасенко Антон (PR #19) |
| BL-10 | Гостей від 1 до місткості | BookingValidatorTest | guestsRange | 0, 1, 3, 4 при місткості 3 | passed | | Панасенко Антон (PR #19) |
| BL-20 | Телефон «+380» і рівно 9 цифр | BookingValidatorTest | invalidPhones | 8 і 10 цифр, без «+», пробіли, літера | passed | | Панасенко Антон (PR #19) |
| BL-20 | Email і телефон, коди INVALID_EMAIL / INVALID_PHONE | BookingValidatorTest | contactValidation | коректні й некоректні | passed | | Панасенко Антон (PR #19) |
| BL-30 | Вихідна ніч — пʼятниця і субота | PriceCalculatorTest | weekendNightIsFridayOrSaturday | чт, пт, сб, нд | failed (пт, нд) | BUG-013 | Мозговой Артем (PR #22) |
| BL-40 | Сезонні коефіцієнти на межах | PriceCalculatorTest | seasonFactorOnBoundaries | 15 дат на межах сезонів | passed | | Мозговой Артем (PR #22) |
| BL-50 | Округлення ночі HALF_UP | PriceCalculatorTest | nightPriceRoundsHalfUp | 33.33 × 1.30 = 43.329 | failed | BUG-014 | Мозговой Артем (PR #22) |
| BL-50 | 6 ночей без знижки | PriceCalculatorTest | sixNightsWithoutDiscount | нд–пт, 615.00 | passed | | Мозговой Артем (PR #22) |
| BL-50 | 7 ночей зі знижкою 10 % | PriceCalculatorTest | sevenNightsWithLongStayDiscount | пн–нд, 657.00 | passed | | Мозговой Артем (PR #22) |
| BL-50 | Недодатний тариф, виїзд ≤ заїзд — виняток | PriceCalculatorTest | invalidInputThrows | 0, −1, той самий день, день раніше | passed | | Мозговой Артем (PR #22) |
| BL-60 | Плата 0 / 50 % / 100 % на межах 7 і 3 днів | AvailabilityTest | cancellationFeeBoundaries | 8, 7, 6, 3, 2, 0 днів | failed (7) | BUG-015 | Панасенко Антон (PR #17) |
| BL-60 | refund і округлення HALF_UP | AvailabilityTest | refundAndRounding | 1000.00; 100.01 | passed | | Панасенко Антон (PR #17) |
| BL-70 | Суміжні бронювання дозволені | AvailabilityTest | backToBackStaysAllowed | виїзд = заїзд іншого | failed | BUG-016 | Панасенко Антон (PR #17) |
| BL-70 | Перетин — зайнято, book кидає IllegalStateException | AvailabilityTest | overlappingStayRejected | перетин на 1 ніч | passed | | Панасенко Антон (PR #17) |
| BL-70 | Інший номер незалежний | AvailabilityTest | otherRoomIsIndependent | номер 102 | passed | | Панасенко Антон (PR #17) |
| BL-70 | Виїзд раніше заїзду — IllegalArgumentException | AvailabilityTest | invalidIntervalThrows | 12.05 → 10.05 | passed | | Панасенко Антон (PR #17) |

Разом 19 юніт-тестів команди (норматив для 3 осіб — 12) і 2 тести-зразки з пакета (`ExampleTest`). Знайдено 6 дефектів модуля (норматив — 3).
