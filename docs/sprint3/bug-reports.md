# Звіти про дефекти demo «СтейНау» (спринт 3)

Звіти за шаблоном 4.11 методички спринта 3. Після налаштування GitHub Issues кожен звіт переноситься в окрему issue з мітками severity, priority, status і sprint:3; номер issue записується в журнал виконання.

| Bug ID | Заголовок | Severity | Priority | Кейс | Вимога |
|---|---|---|---|---|---|
| [BUG-001](#bug-001) | Пошук доступності показує номер Suite як вільний на дати, що перетинаються з наявним бронюванням | Major | P1 | TC-006 | F-30, F-40 |
| [BUG-002](#bug-002) | «Our Rooms» показує лише перші три номери: створений адміністратором номер не з'являється на головній | Major | P1 | TC-021 | F-90, F-20 |
| [BUG-003](#bug-003) | Спроба забронювати зайнятий номер завершується помилкою сторінки «This page couldn't load» замість повідомлення | Major | P2 | TC-006 | F-40 |
| [BUG-004](#bug-004) | Помилки валідації форми бронювання не називають поле: «must not be empty», «size must be between 3 and 18» | Normal | P2 | TC-009 | GUI-60, F-60 |
| [BUG-005](#bug-005) | Контактна форма показує помилки валідації під кнопкою Submit, а не над нею | Minor | P3 | TC-013 | F-70, GUI-60 |
| [BUG-006](#bug-006) | Невдалий вхід до адмінпанелі не позначає поля Username і Password як помилкові | Minor | P3 | TC-018 | GUI-70 |
| [BUG-007](#bug-007) | Після Logout адміністратора відкривається головна сторінка, а не сторінка входу | Minor | P3 | TC-019 | F-85 |
| [BUG-008](#bug-008) | Створення номера без ціни: повідомлення «Failed to create room» не вказує причину | Minor | P3 | TC-022 | F-90 |
| [BUG-009](#bug-009) | Календар на сторінці номера показує поточний місяць і не виділяє вибраний інтервал дат | Normal | P3 | TC-007 | F-50 |
| [BUG-010](#bug-010) | Тема повідомлення зі 100 символів у переліку адмінпанелі перекриває кнопку видалення | Trivial | P3 | TC-016 | F-100 |

## BUG-001

**Title:** Пошук доступності показує номер Suite як вільний на дати, що перетинаються з наявним бронюванням  
**Severity:** Major  **Priority:** P1  
**Linked:** test case TC-006; requirement F-30, F-40 (SRS 1.1)

### Description

F-30 і F-40 (SRS 1.1) вимагають показувати лише номери, вільні на вибраний інтервал. Після збереженого бронювання номера 103 на 10–12.05.2027 пошук на 11–13.05.2027 показує Suite як вільний; відповідь /ui-api/room?checkin=2027-05-11&checkout=2027-05-13 також містить 103. Гість бачить номер доступним, а бронювання потім завершується помилкою (BUG-003). Саме подвійні бронювання стали причиною створення відділу якості. Severity Major: основна функція пошуку дає хибний результат. P1: стосується головного шляху гостя.

### Steps to reproduce

1. Відкрити https://automationintesting.online у Chrome (нове вікно інкогніто).
2. Відкрити https://automationintesting.online/reservation/3?checkin=2027-05-10&checkout=2027-05-12, натиснути «Reserve Now».
3. Ввести Firstname «Olena», Lastname «Testova», Email «olena.testova@example.com», Phone «380501234567», натиснути «Reserve Now». Проміжний результат: «Booking Confirmed 2027-05-10 - 2027-05-12».
4. Відкрити https://automationintesting.online/, у віджеті доступності ввести Check In 11/05/2027, Check Out 13/05/2027.
5. Натиснути «Check Availability».

### Actual result

У «Our Rooms» показано картку Suite «£225 per night» з посиланням /reservation/3?checkin=2027-05-11&checkout=2027-05-13.

### Expected result

Картки Suite немає: номер 103 зайнятий на ніч 11.05 (F-30, F-40 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** Мозговой Артем(рецензент, дата)10.12.2026

## BUG-002

**Title:** «Our Rooms» показує лише перші три номери: створений адміністратором номер не з'являється на головній  
**Severity:** Major  **Priority:** P1  
**Linked:** test case TC-021; requirement F-90, F-20 (SRS 1.1)

### Description

F-90 (SRS 1.1): створений номер з'являється в адмінпанелі та в «Our Rooms». Номер 9309 створено, /api/room повертає 4 номери, але сторінка показує лише картки Single, Double, Suite. Гості не можуть знайти і забронювати нові номери з головної. Severity Major: функція керування номерами працює не повністю. P1: блокує продаж нових номерів.

### Steps to reproduce

1. Відкрити https://automationintesting.online/admin у Chrome (нове вікно інкогніто), увійти admin / password.
2. На сторінці Rooms ввести Room # «9309», Type «Family», Accessible «true», Price «149», позначити WiFi і Safe, натиснути «Create». Проміжний результат: рядок 9309 у переліку.
3. Відкрити https://automationintesting.online/ і переглянути розділ «Our Rooms».

### Actual result

Показано три картки: Single, Double, Suite. Картки Family «£149 per night» немає (у тому числі після оновлення сторінки і після «Check Availability»).

### Expected result

У «Our Rooms» є картка Family «£149 per night» разом з іншими номерами (F-90 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:**Мозговой Артем(рецензент, дата)10.12.2026

## BUG-003

**Title:** Спроба забронювати зайнятий номер завершується помилкою сторінки «This page couldn't load» замість повідомлення  
**Severity:** Major  **Priority:** P2  
**Linked:** test case TC-006; requirement F-40 (SRS 1.1)

### Description

F-40 (SRS 1.1): запит на зайнятий номер отримує повідомлення «Room is no longer available» без створення запису. Фактично сервер відповідає 409, а сторінка падає з помилкою JavaScript (TypeError: Cannot read properties of undefined (reading 'length')) і показує «This page couldn't load». Бронювання не створюється, але гість не отримує пояснення. Severity Major: сторінка непрацездатна. P2: проявляється лише на зайнятих датах (через BUG-001 — часто).

### Steps to reproduce

1. Виконати кроки 1–3 BUG-001 (бронювання номера 103 на 10–12.05.2027).
2. Відкрити https://automationintesting.online/reservation/3?checkin=2027-05-11&checkout=2027-05-13, натиснути «Reserve Now».
3. Ввести Firstname «Petro», Lastname «Dubliak», Email «petro.dubliak@example.com», Phone «380509998877», натиснути «Reserve Now».

### Actual result

Запит POST /ui-api/booking повертає 409; сторінка замінюється на «This page couldn't load» з кнопками Reload і Back; у консолі TypeError.

### Expected result

Форма лишається відкритою з повідомленням «Room is no longer available», бронювання не створено (F-40 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** Мозговой Артем(рецензент, дата)10.12.2026

## BUG-004

**Title:** Помилки валідації форми бронювання не називають поле: «must not be empty», «size must be between 3 and 18»  
**Severity:** Normal  **Priority:** P2  
**Linked:** test case TC-009; requirement GUI-60, F-60 (SRS 1.1)

### Description

GUI-60 (SRS 1.1) вимагає, щоб кожна помилка вказувала поле і правило («<Field> is required»). За порожньої форми показано 7 пунктів, з яких лише два називають поле (Firstname, Lastname); решта — «must not be empty», «size must be between 3 and 18», «size must be between 11 and 21», «size must be between 3 and 30». Гість не розуміє, яке поле виправити. Severity Normal: бронювання можна завершити, але з незручністю. P2.

### Steps to reproduce

1. Відкрити https://automationintesting.online/reservation/1?checkin=2027-08-02&checkout=2027-08-04 у Chrome (нове вікно інкогніто).
2. Натиснути «Reserve Now».
3. Не заповнюючи поля, натиснути «Reserve Now».

### Actual result

Над кнопкою перелік із 7 пунктів: «must not be empty», «size must be between 3 and 18», «Firstname should not be blank», «Lastname should not be blank», «must not be empty», «size must be between 11 and 21», «size must be between 3 and 30» (порядок може змінюватися).

### Expected result

Кожен пункт називає поле: «Firstname is required», «Phone is required» тощо (GUI-60 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** Мозговой Артем(рецензент, дата)10.12.2026

## BUG-005

**Title:** Контактна форма показує помилки валідації під кнопкою Submit, а не над нею  
**Severity:** Minor  **Priority:** P3  
**Linked:** test case TC-013; requirement F-70, GUI-60 (SRS 1.1)

### Description

F-70 (SRS 1.1): за некоректних даних над кнопкою показується перелік помилок; GUI-60: помилки — перед кнопкою надсилання. Фактично блок помилки розташований під кнопкою Submit. Відтворюється для теми, повідомлення і телефону (TC-013, TC-014, TC-015). Severity Minor: проблема інтерфейсу, функція працює. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/ у Chrome (нове вікно інкогніто), перейти до «Send Us a Message».
2. Ввести Name «Oksana Test», Email «oksana.test@example.com», Phone «38050123456», Subject «Hell», Message «Booking question for summer.».
3. Натиснути «Submit».

### Actual result

Під кнопкою Submit — блок «Subject must be between 5 and 100 characters.»; повідомлення не надіслано.

### Expected result

Той самий текст над кнопкою Submit (F-70, GUI-60 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** Мозговой Артем(рецензент, дата)10.12.2026

## BUG-006

**Title:** Невдалий вхід до адмінпанелі не позначає поля Username і Password як помилкові  
**Severity:** Minor  **Priority:** P3  
**Linked:** test case TC-018; requirement GUI-70 (SRS 1.1)

### Description

GUI-70 (SRS 1.1): при неправильних облікових даних поля форми входу позначаються як помилкові. Фактично показано лише текст «Invalid credentials»; клас полів і колір рамки не змінюються, aria-invalid відсутній. Доступ не надається, тому Minor. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/admin у Chrome (нове вікно інкогніто).
2. Ввести Username «admin», Password «wrongpass1».
3. Натиснути «Login».

### Actual result

Над полями текст «Invalid credentials»; поля Username і Password мають звичайну сіру рамку (rgb(222, 226, 230)), класу помилки немає.

### Expected result

Поля Username і Password позначено як помилкові (червона рамка / стан invalid) (GUI-70 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** _(рецензент, дата)_

## BUG-007

**Title:** Після Logout адміністратора відкривається головна сторінка, а не сторінка входу  
**Severity:** Minor  **Priority:** P3  
**Linked:** test case TC-019; requirement F-85 (SRS 1.1)

### Description

F-85 (SRS 1.1): після Logout система повертає на сторінку входу. Фактично відкривається головна гостьова сторінка /. Доступ до адмінпанелі після виходу закрито правильно, тому Minor. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/admin у Chrome (нове вікно інкогніто), увійти admin / password.
2. Натиснути «Logout» у шапці адмінпанелі.

### Actual result

Відкрито https://automationintesting.online/ (головна сторінка готелю).

### Expected result

Відкрито /admin зі сторінкою входу (F-85 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** _(рецензент, дата)_

## BUG-008

**Title:** Створення номера без ціни: повідомлення «Failed to create room» не вказує причину  
**Severity:** Minor  **Priority:** P3  
**Linked:** test case TC-022; requirement F-90 (SRS 1.1)

### Description

Номер без ціни правильно не створюється, але повідомлення «Failed to create room» не пояснює, що не так, і поле Price не позначено. Адміністратор мусить вгадувати. Severity Minor: зручність. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/admin у Chrome (нове вікно інкогніто), увійти admin / password.
2. На сторінці Rooms ввести Room # «9310», Type «Single», поле Price залишити порожнім.
3. Натиснути «Create».

### Actual result

Під формою червоний блок «Failed to create room»; рядка 9310 немає.

### Expected result

Повідомлення називає поле і правило, наприклад «Price is required»; поле Price позначено (F-90 SRS 1.1, вимога до валідації вводу).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** _(рецензент, дата)_

## BUG-009

**Title:** Календар на сторінці номера показує поточний місяць і не виділяє вибраний інтервал дат  
**Severity:** Normal  **Priority:** P3  
**Linked:** test case TC-007; requirement F-50 (SRS 1.1)

### Description

F-50 (SRS 1.1): на сторінці номера є календар із виділеним інтервалом. Для checkin=2027-06-15, checkout=2027-06-18 календар відкривається на грудні 2026 і не виділяє жодної дати; гість не бачить вибраний інтервал. Знайдено під час TC-007. Severity Normal. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/reservation/1?checkin=2027-06-15&checkout=2027-06-18 у Chrome (нове вікно інкогніто).
2. Переглянути календар у блоці «Book This Room».

### Actual result

Заголовок календаря «December 2026»; дати 15–17.06.2027 не виділені.

### Expected result

Календар показує червень 2027 з виділеним інтервалом 15–18.06.2027 (F-50 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** _(рецензент, дата)_

## BUG-010

**Title:** Тема повідомлення зі 100 символів у переліку адмінпанелі перекриває кнопку видалення  
**Severity:** Trivial  **Priority:** P3  
**Linked:** test case TC-016; requirement F-100 (SRS 1.1)

### Description

Тема без пробілів довжиною 100 символів (допустима за F-70) не переноситься і заходить на стовпець з кнопкою видалення. Косметичний дефект, видалення залишається доступним. Severity Trivial. P3.

### Steps to reproduce

1. Відкрити https://automationintesting.online/ у Chrome (нове вікно інкогніто), у «Send Us a Message» ввести Name «Oksana Test», Email «oksana.test@example.com», Phone «38050123456», Subject — 100 символів «S», Message «Booking question for summer.», натиснути «Submit».
2. Відкрити https://automationintesting.online/admin, увійти admin / password, відкрити «Messages».

### Actual result

Рядок «Oksana Test» має тему, що виходить за межі стовпця і перекриває піктограму видалення.

### Expected result

Тема переноситься або обрізається в межах стовпця; піктограма видалення не перекривається (F-100 SRS 1.1).

### Environment

demo https://automationintesting.online, restful-booker-platform v2.2, 06.12.2026; Chromium 156.0.8078.129 (вбудований браузер Claude Desktop), macOS, 1440×900, мова ru; гість без входу або admin / password

**Reporter:** Панасенко  **Date:** 06.12.2026  **Status:** New  **Reviewer:** _(рецензент, дата)_

