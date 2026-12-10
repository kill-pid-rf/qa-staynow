# UI-сценарії WebDriver (спринт 4)

Тести в `src/test/java/ua/kpi/tzyapz/staynow/ui/`, тег `ui`, headless Chrome 1440×900, явні очікування `WebDriverWait` 10 с, без `Thread.sleep`. Базова адреса — `-Dbase.url=…` (за замовчуванням https://automationintesting.online). Видимий браузер — `-Dheaded=true`.

| TC | Тест-метод | Кроки | Локатори | Перевірки |
|---|---|---|---|---|
| TC-001 | HomePageUiTest.homePageMenuAndAdminLink | відкрити /, прочитати меню, натиснути Admin | `nav`, `linkText Book Now`, `linkText Admin`, `id doLogin` | м'які: 6 пунктів меню і Book Now (assertAll); жорстка: кнопка Login на /admin |
| TC-005 | HomePageUiTest.availabilitySearchPassesDatesToBookNow | ввести 05/04/2027 – 07/04/2027, Check Availability | `#booking input.form-control`, кнопка за текстом, `.room-card a.btn` | кожне посилання Book now містить checkin і checkout |
| TC-012 | ContactFormUiTest.minimalValidLengthsShowThanks | заповнити форму мінімальними довжинами, Submit | `id name/email/phone/subject/description` | подяка з іменем і темою |
| TC-013 | ContactFormUiTest.shortSubjectIsRejected | тема з 4 символів, Submit | `#contact .alert` | текст помилки довжини; подяки немає |
| TC-017 | AdminLoginUiTest.validLoginOpensRooms | вхід admin / password | `id username/password/doLogin/createRoom` | URL /admin/rooms, форма створення номера, Logout |
| TC-018 | AdminLoginUiTest.wrongPasswordDeniesAccess | вхід із wrongpass1, перехід на /admin/rooms | ті самі | «Invalid credentials», форма входу, немає createRoom |

Разом 6 UI-тестів (норматив для 3 осіб — 4).

Selenium IDE: проєкт [../../selenium-ide/staynow.side](../../selenium-ide/staynow.side) — сценарії TC-012 і TC-017. Прогін у Selenium IDE та експорт у Java JUnit не виконано: станом на 10.12.2026 розширення Selenium IDE недоступне в Chrome Web Store (знято під час переходу Chrome на Manifest V3); доступна лише версія для Firefox. Ті самі сценарії TC-012 і TC-017 автоматизовано у WebDriver (`ContactFormUiTest`, `AdminLoginUiTest`) і пройдено 10.12.2026 — див. [surefire-summary.md](surefire-summary.md).
