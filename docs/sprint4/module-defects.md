# Дефекти модуля бізнес-логіки v1 (спринт 4)

Формат — шаблон 4.11 спринта 3. Мітки в трекері: `module`, `sprint:4`, `severity:*`, `priority:*`. Середовище для всіх: модуль `staynow-module` 1.0.0, JDK 17+, Maven 3.9, `mvn clean test`, 06.12.2026. Кроки відтворення: клонувати репозиторій, виконати `mvn clean test`, переглянути звіт Surefire для названого тесту.

| Bug ID | Вимога | Тест | Фактично | Очікувано | Severity | Priority |
|---|---|---|---|---|---|---|
| BUG-011 | BL-10 | BookingValidatorTest.nightsRange [30 ночей] | 30 ночей повертає NIGHTS_OUT_OF_RANGE (умова `nights >= 30`) | 30 ночей допустимо, помилки немає | Major | P2 |
| BUG-012 | BL-10 | BookingValidatorTest.checkInYesterdayIsRejected | заїзд учора з виїздом у майбутньому — помилок немає; перевіряється дата виїзду, а не заїзду | CHECK_IN_IN_PAST | Critical | P1 |
| BUG-013 | BL-30 | PriceCalculatorTest.weekendNightIsFridayOrSaturday | пʼятниця → false, неділя → true (вихідними вважаються сб і нд) | пʼятниця і субота → true, неділя → false | Major | P1 |
| BUG-014 | BL-50 | PriceCalculatorTest.nightPriceRoundsHalfUp | 33.33 × 1.30 = 43.32 (округлення DOWN) | 43.33 (HALF_UP) | Normal | P2 |
| BUG-015 | BL-60 | AvailabilityTest.cancellationFeeBoundaries [7 днів] | плата 500.00 (умова `days > 7`) | 0.00 — за 7 днів скасування безкоштовне | Major | P1 |
| BUG-016 | BL-70 | AvailabilityTest.backToBackStaysAllowed | заїзд у день виїзду попереднього гостя — номер «зайнятий» (закриті інтервали) | true: інтервали [checkIn, checkOut) напіввідкриті | Major | P2 |

## Обґрунтування severity

- **BUG-012 Critical:** модуль приймає бронювання з датою заїзду в минулому — некоректні дані потрапляють у систему.
- **BUG-013, BUG-015 Major, P1:** гість платить неправильну суму (надбавка за неділю замість пʼятниці; штраф за скасування, що мало бути безкоштовним). Грошова помилка видна кожному гостю.
- **BUG-011, BUG-016 Major, P2:** допустимі бронювання відхиляються (30 ночей; суміжні дати), готель втрачає продажі.
- **BUG-014 Normal:** розбіжність у копійці на ніч, накопичується в підсумку.

Тести, що падають, залишаються в наборі: у спринті 5 вони перевірять виправлення у v2.
