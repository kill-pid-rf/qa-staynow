# UI-сценарії WebDriver (спринт 4)

Тести в `src/test/java/ua/kpi/tzyapz/staynow/ui/`, тег `ui`, headless Chrome 1440×900, явні очікування `WebDriverWait` 10 с, без `Thread.sleep`. Базова адреса — `-Dbase.url=…` (за замовчуванням https://automationintesting.online). Видимий браузер — `-Dheaded=true`.

| TC | Тест-метод | Кроки | Локатори | Перевірки |
|---|---|---|---|---|
| TC-001 | HomePageUiTest.homePageMenuAndAdminLink | відкрити /, прочитати меню, натиснути Admin | `nav`, `linkText Book Now`, `linkText Admin`, `id doLogin` | м'які: 6 пунктів меню і Book Now (assertAll); жорстка: кнопка Login на /admin |
| TC-005 | HomePageUiTest.availabilitySearchPassesDatesToBookNow | ввести 05/04/2027 – 07/04/2027, Check Availability | `#booking input.form-control`, кнопка за текстом, `.room-card a.btn` | кожне посилання Book now містить checkin і checkout |
| TC-012 | ContactFormUiTest.minimalValidLengthsShowThanks | заповнити форму мінімальними довжинами, Submit | `id name/email/phone/subject/description` | подяка з іменем і темою |
| TC-013 | ContactFormUiTest.shortSubjectIsRejected | тема з 4 символів, Submit | `#contact .alert`, кнопка Submit за текстом | текст помилки довжини; подяки немає; блок помилки **над** кнопкою Submit (F-70, GUI-60) — на demo падає, BUG-005 |
| TC-017 | AdminLoginUiTest.validLoginOpensRooms | вхід admin / password | `id username/password/doLogin/createRoom` | URL /admin/rooms, форма створення номера, Logout |
| TC-018 | AdminLoginUiTest.wrongPasswordDeniesAccess | вхід із wrongpass1, перехід на /admin/rooms | ті самі; стан поля — клас `is-invalid` або `aria-invalid="true"` | поля Username і Password позначено помилковими (GUI-70) — на demo падає, BUG-006; після переходу на /admin/rooms — форма входу, немає createRoom |

Разом 6 UI-тестів (норматив для 3 осіб — 4).

Зміни 13.12.2026 за рев'ю: перевірки TC-013 і TC-018 доповнено тими частинами очікуваного результату, через які ці кейси впали вручну в спринті 3. Раніше тести перевіряли лише текст помилки й відсутність доступу, тому проходили попри BUG-005 і BUG-006; тепер вони падають, доки дефекти не виправлено.

Selenium IDE: проєкт [../../selenium-ide/staynow.side](../../selenium-ide/staynow.side) — сценарії TC-005, TC-012 і TC-017. 10.12.2026 прогін не виконано: розширення недоступне в Chrome Web Store. 13.12.2026 Панасенко Антон встановив Selenium IDE у Firefox, записав сценарій TC-005 (валідна форма Contact, перевірка тексту подяки) і експортував його в Java JUnit: [TC005contactformvalidTest.java](../../selenium-ide/export/TC005contactformvalidTest.java). Відтворення всіх трьох сценаріїв у IDE впало на першому введенні тексту з помилкою `n.createEvent(...).initKeyEvent is not a function`; заміна `type` на `send keys` дала ту саму помилку. Це несумісність розширення з поточним Firefox, а не дефект продукту; скріншоти — [selenium-ide/evidence/](../../selenium-ide/evidence/). Ті самі перевірки автоматизовано у WebDriver (`ContactFormUiTest`, `AdminLoginUiTest`) — див. [surefire-summary.md](surefire-summary.md).
