Продукт: «ШопЛайн» | Спринт: 4 | Дата планування: 26.10.2026 | Дата оновлення: 01.12.2026 | Автор: Пінчук А. (Скрам-майстер)

# Таблиця розподілу задач — Спринт 4 «Автоматизація»

| № | Задача / підзадача | Роль | Виконавець | Оцінка, год | Факт, год | Статус | Артефакт / посилання | Рецензент |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Складання й оновлення матриці покриття під `SRS-1.1` (BL-вимоги та UI → тести) | ТА | Плотко В. | 2 | 3 | готово | `docs/sprint4/coverage-matrix.md` (PR #29) | Пінчук А. (reviewed) |
| 2 | Розгортання проєкту `code/starter`, `.gitignore` та підключення модуля `shopline/v1` | ІТ | Касян С., Пінчук А. | 1 | 1.5 | готово | `code/modules/shopline/v1/`, `.gitignore` | Прохоренко М. (reviewed) |
| 3 | Опис 6 UI-сценаріїв під 6 окремих тест-кейсів Спринту 3 (`TC-004`, `TC-005`, `TC-010`, `TC-012`, `TC-014`, `TC-018`) | ТА | Плотко В. | 2 | 3 | готово | `docs/sprint4/ui-scenarios.md` (PR #28) | Пінчук А. (reviewed) |
| 4 | Запис 2 UI-сценаріїв у Selenium IDE та експорт у Java | ІТ | Касян С. | 2 | 2 | готово | `selenium-ide/` | Плотко В. (reviewed) |
| 5 | Написання та доопрацювання 6 WebDriver UI-тестів (`@Tag("ui")`) | ІТ | Касян С. | 5 | 6 | у роботі (`TC-014` готово у PR #30; 4 класи на доопрацюванні за Code Review Issue) | `code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/ui/` | Пінчук А. (reviewed PR #30, відкрито Code Review Issue) |
| 6 | Юніт-тести (8 методів): `DiscountCalculatorTest.java` (BL-50, BL-60 за `SRS-1.1`) | КТ | Прохоренко М. | 3 | 4 | готово | `code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/DiscountCalculatorTest.java` | Пінчук А. (reviewed) |
| 7 | Юніт-тести (7 методів): `CartTest.java` (BL-10, BL-20, включно з `addItem_rejectsBlankName` та межами) | ТА | Плотко В., Пінчук А. | 3 | 3.5 | готово | `code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/CartTest.java` (PR #21) | Пінчук А. (reviewed) |
| 8 | Юніт-тести (11 методів): `CartTest.java` (BL-30, BL-40) | ІТ | Касян С. | 3 | 3 | готово | `code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/CartTest.java` | Пінчук А. (reviewed) |
| 9 | Юніт-тести (9 методів): `PromoCodeValidatorTest.java` (BL-70, BL-80 за `SRS-1.1`) | СМ | Пінчук А. | 3 | 3.5 | готово | `code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/PromoCodeValidatorTest.java` | Прохоренко М. (reviewed) |
| 10 | Оформлення 8 дефектів модуля v1 (`BUG-010`..`BUG-017`) | Всі | Команда | 2 | 3 | готово | GitHub Issues `#19`, `#20`, `#22`–`#27` (мітка `module`) | Пінчук А., Прохоренко М. (reviewed) |
| 11 | Code Review усіх тест-класів і звітів про дефекти за чек-листом §5.3 | СМ | Пінчук А. | 3 | 4 | готово (зауваження по 4 UI-класах зафіксовано в Issue) | PR `#21`, `#28`, `#29`, `#30`, Issues `#19`–`#27`, Code Review Issue, `coverage-matrix.md` | Прохоренко М. (reviewed) |
| 12 | Оформлення `docs/sprint4/README.md`, протоколу `surefire-summary.md` та Досьє v4 | КТ | Прохоренко М., Пінчук А. | 3 | 4 | у роботі (`README.md` і unit-блок `surefire-summary.md` оновлено; очікує фінальний UI-прогін) | `docs/sprint4/README.md`, `docs/sprint4/surefire-summary.md` | Касян С. (очікує фінальної перевірки) |
| 13 | Ведення `task-board.md`, дейліки та протокол ретроспективи | СМ | Пінчук А. | 2 | 2.5 | готово | `docs/sprint4/task-board.md`, `docs/sprint4/retro.md` | Прохоренко М. (reviewed) |
