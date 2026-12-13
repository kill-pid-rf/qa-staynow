Експорт сценаріїв `../staynow.side` у Java JUnit (Selenium IDE → ⋮ біля тесту → Export → Java JUnit). Експорт довідковий і не збирається Maven.

- 10.12.2026: експорт не виконано — розширення Selenium IDE недоступне в Chrome Web Store.
- 13.12.2026 (Панасенко Антон): Selenium IDE встановлено у Firefox, записано TC-005 і експортовано: `TC005contactformvalidTest.java`.

Відтворення в самій IDE падає на командах введення тексту (`type`, `send keys`) з помилкою `n.createEvent(...).initKeyEvent is not a function` — несумісність розширення з поточним Firefox. Скріншоти: [../evidence/](../evidence/).
