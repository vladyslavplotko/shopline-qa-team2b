# Спринт 4 — Автоматизація тестування: JUnit 5 і Selenium WebDriver 4

**Продукт:** П1 «ШопЛайн» (інтернет-магазин інструментів і садового обладнання)  
**Команда:** 2b (4 особи)  
**Версія модуля бізнес-логіки:** `v1` (`code/modules/shopline/v1`)  
**Специфікація очікуваної поведінки:** `docs/sprint2/SRS-1.1.md`  
**Демо-застосунок для UI-тестів:** `https://practicesoftwaretesting.com`

---

## 1. Розподіл ролей та авторів тестів у Спринті 4

| Учасник | Роль у Спринті 4 | Написані тест-класи та артефакти | К-сть тест-методів |
| :--- | :--- | :--- | :---: |
| **Прохоренко М.П.** | Керівник тестування (КТ) | `DiscountCalculatorTest.java` (`BL-50`, `BL-60`), `BUG-014`, `BUG-015`, `BUG-016`, `BUG-017`, `surefire-summary.md`, `README.md`, Досьє якості v4 | 8 unit-методів |
| **Плотко В.** | Тест-аналітик (ТА) | `CartTest.java` (част. 1: `BL-10`, `BL-20`), `BUG-010`, `BUG-011`, `coverage-matrix.md`, `ui-scenarios.md` | 7 unit-методів |
| **Касян С.** | Інженер з тестування (ІТ / SDET) | `CartTest.java` (част. 2: `BL-20`, `BL-30`, `BL-40`), 5 класів WebDriver у пакеті `ui/` (6 сценаріїв: `TC-004`, `TC-005`, `TC-010`, `TC-012`, `TC-014`, `TC-018`), `selenium-ide/shopline.side` + експорт у Java | 11 unit-методів + 6 UI-методів |
| **Пінчук А.П.** | Скрам-майстер / Рецензент (СМ) | `PromoCodeValidatorTest.java` (`BL-70`, `BL-80`), `BUG-012`, `BUG-013`, Code Review тест-класів за чек-листом §5.3, `task-board.md`, `retro.md` | 9 unit-методів |

---

## 2. Виконання нормативів команди (для 4 осіб за §6 методички)

| Показник | Норматив (4 особи) | Фактично виконано | Статус |
| :--- | :---: | :---: | :---: |
| Юніт-тестів JUnit 5 (методів `@Test` / `@ParameterizedTest`) | ≥ 16 | **35 авторських методів** (37 разом із базовим `ExampleTest`; **60 запусків**, 46 Passed, 14 Failures) | Виконано |
| Юніт-тестів на кожного учасника | ≥ 3 | **від 7 до 11 методів** на кожного (7 / 11 / 8 / 9) | Виконано |
| UI-сценаріїв Selenium WebDriver (`@Tag("ui")`) | ≥ 6 | **6 тест-методів** за 6 окремими кейсами Спринту 3 (`TC-004`, `TC-005`, `TC-010`, `TC-012`, `TC-014`, `TC-018`) | Виконано |
| Сценаріїв у Selenium IDE (`*.side` + експорт) | 1–2 | **2 сценарії** (`selenium-ide/shopline.side` + 2 експорти в `selenium-ide/export/`) | Виконано |
| Виявлених дефектів модуля `v1` у трекері (`module`) | ≥ 4 | **8 дефектів** (`BUG-010` .. `BUG-017`: усі 6 закладених + 2 розбіжності з `SRS-1.1`) | Виконано |

---

## 3. Інструкція зі збирання та запуску тестів «з нуля»

### Передумови
- **JDK 17** (`java -version` показує `17.x`)
- **Apache Maven 3.9+** (`mvn -v`)
- **Google Chrome** (актуальна версія; драйвер завантажується автоматично через Selenium Manager)

### Команди запуску з кореня репозиторію

```bash
# Клонування репозиторію
git clone [https://github.com/vladyslavplotko/shopline-qa-team2b.git](https://github.com/vladyslavplotko/shopline-qa-team2b.git)
cd shopline-qa-team2b

# 1. Запуск усіх юніт-тестів JUnit 5 (UI-тести виключені за замовчуванням)
mvn -f code/modules/shopline/v1/pom.xml clean test

# 2. Запуск окремого тест-класу модуля
mvn -f code/modules/shopline/v1/pom.xml test -Dtest=DiscountCalculatorTest

# 3. Запуск усіх тестів включно з UI-тестами Selenium WebDriver (headless-режим)
mvn -f code/modules/shopline/v1/pom.xml test -DexcludedGroups=none

# 4. Запуск лише UI-тестів Selenium WebDriver
mvn -f code/modules/shopline/v1/pom.xml test -DexcludedGroups=none -Dgroups=ui
```

---

## 4. Перелік виявлених дефектів модуля бізнес-логіки `v1` (GitHub Issues, мітка `module`)

| ID дефекту | Severity / Priority | Вимога SRS-1.1 | Тест-клас і метод, що фіксує дефект | Короткий опис розбіжності |
| :--- | :---: | :--- | :--- | :--- |
| **`BUG-010`** | Major / P2 | BL-20, BL-30 | `CartTest#addItem_sameSkuIncrementsExistingRow` | Повторне додавання товару з тим самим SKU перезаписує кількість замість її збільшення |
| **`BUG-011`** | Major / P2 | BL-10, BL-40 | `CartTest#changeQty_rejects0And100` | Константа `MAX_QTY = 100` замість `99` дозволяє встановити недопустиму кількість 100 одиниць |
| **`BUG-012`** | Major / P2 | BL-70 | `PromoCodeValidatorTest#validate_expirationDateBoundary` | Умова `!today.isBefore(expiresOn)` відхиляє дійсний промокод в останній день дії (`today == expiresOn`) |
| **`BUG-013`** | Critical / P1 | BL-70, BL-80 | `PromoCodeValidatorTest#validate_usedOneTimeCodeIsRejected` | Відсутня перевірка прапорців `singleUse && used`: вже використаний одноразовий промокод приймається повторно |
| **`BUG-014`** | Major / P2 | BL-50 | `DiscountCalculatorTest#volumeDiscountPercent_respectsAllThresholds` | На граничній сумі `5000.00` грн повертає знижку `5%` замість `10%` через строгу умову `>` замість `>=` |
| **`BUG-015`** | Major / P2 | BL-50 | `DiscountCalculatorTest#volumeDiscount_roundsHalfUp` | Сума знижки округлюється за `RoundingMode.DOWN` (`116.66` грн) замість `HALF_UP` (`116.67` грн) |
| **`BUG-016`** | Major / P2 | BL-10 | `CartTest#addItem_rejectsBlankName` | Метод `Cart.addItem` приймає порожній або `null` параметр `name` без `IllegalArgumentException` |
| **`BUG-017`** | Major / P2 | BL-60 | `DiscountCalculatorTest#shippingFee_respects2000Threshold` | У `DiscountCalculator.shippingFee` задано поріг безкоштовної доставки `1500.00` грн замість `2000.00` грн за `SRS-1.1` |

---

## 5. Висновок про стан модуля бізнес-логіки `v1`

Модуль бізнес-логіки «ШопЛайн» версії `v1` покрито **35 авторськими юніт-тестами JUnit 5** (**60 параметризованих запусків**) за всіма вимогами розділу BL специфікації `docs/sprint2/SRS-1.1.md` (`BL-10`..`BL-80`). За результатами автоматизованого прогону виявлено та задокументовано у GitHub Issues **8 дефектів реалізації** (1 Critical, 7 Major), пов'язаних із порушенням граничних умов, правил округлення грошових сум, контролю повторного використання одноразових промокодів та валідації назви товару.

Усі юніт-тести, що фіксують виявлені дефекти, залишено в наборі «червоними» згідно з розділом 4.9 методички для автоматичної верифікації виправлень у версії модуля `v2` у Спринті 5. Набір UI-тестів Selenium WebDriver покриває 6 окремих тест-кейсів Спринту 3 (`TC-004`, `TC-005`, `TC-010`, `TC-012`, `TC-014`, `TC-018`) і проходить стабільно (`Tests run: 6, Failures: 0, Errors: 0`).

---

## 6. Навігація по артефактах Спринту 4

- **Матриця покриття BL та UI:** [`docs/sprint4/coverage-matrix.md`](./coverage-matrix.md)
- **Специфікація UI-сценаріїв:** [`docs/sprint4/ui-scenarios.md`](./ui-scenarios.md)
- **Протокол запуску Surefire:** [`docs/sprint4/surefire-summary.md`](./surefire-summary.md)
- **Дошка задач:** [`docs/sprint4/task-board.md`](./task-board.md)
- **Протокол ретроспективи:** [`docs/sprint4/retro.md`](./retro.md)
- **Проєкт Selenium IDE та експорт:** [`selenium-ide/`](../../selenium-ide/)
- **Вихідний код модуля та автотестів:** [`code/modules/shopline/v1/`](../../code/modules/shopline/v1/)
- **Звіти про дефекти модуля (`BUG-010`..`BUG-017`):** [GitHub Issues (мітка `module`)](https://github.com/vladyslavplotko/shopline-qa-team2b/issues)
