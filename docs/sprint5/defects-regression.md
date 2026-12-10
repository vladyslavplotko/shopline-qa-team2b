# Звіт про регресійний дефект v2 — «ШопЛайн»

**Продукт:** «ШопЛайн»
**Спринт:** 5 — «Регресія і звіт про якість»
**Дата:** 10.12.2026
**Автор:** Плотко В. (Інженер з тестування)
**GitHub Issue:** [#38 — BUG-018](https://github.com/vladyslavplotko/shopline-qa-team2b/issues/38)

## BUG-018 — Регресія v2: зміна граничної умови `shippingFee` на 1500.00 грн

**Severity:** Major
**Priority:** P2
**Пов'язана вимога:** BL-60
**Компонент:** `code/modules/shopline/v1` та `code/modules/shopline/v2`
**Метод:** `DiscountCalculator.shippingFee(BigDecimal subtotalAfterDiscount)`

### Опис

У версії v2 змінено оператор порівняння в методі `DiscountCalculator.shippingFee`:

- **v1:** `subtotalAfterDiscount.compareTo(FREE_SHIPPING_FROM) >= 0`
- **v2:** `subtotalAfterDiscount.compareTo(FREE_SHIPPING_FROM) > 0`

В обох версіях `FREE_SHIPPING_FROM = 1500`. Через зміну оператора результат для суми рівно 1500.00 грн відрізняється: v1 повертає 0.00 грн, v2 повертає 120.00 грн.

### Автоматизований тест

В обидві версії `DiscountCalculatorTest` додано однаковий JUnit 5 тестовий метод:

`DiscountCalculatorTest#shippingFee_at1500BoundaryReturnsZero`

Посилання на реалізацію тесту:

- [DiscountCalculatorTest — v1](https://github.com/vladyslavplotko/shopline-qa-team2b/blob/sprint5/regression-results/code/modules/shopline/v1/src/test/java/ua/kpi/tzyapz/shopline/DiscountCalculatorTest.java#L130-L136)
- [DiscountCalculatorTest — v2](https://github.com/vladyslavplotko/shopline-qa-team2b/blob/sprint5/regression-results/code/modules/shopline/v2/src/test/java/ua/kpi/tzyapz/shopline/DiscountCalculatorTest.java#L130-L136)

Команди ізольованого запуску:

```powershell
mvn -f code/modules/shopline/v1/pom.xml "-Dtest=DiscountCalculatorTest#shippingFee_at1500BoundaryReturnsZero" test
mvn -f code/modules/shopline/v2/pom.xml "-Dtest=DiscountCalculatorTest#shippingFee_at1500BoundaryReturnsZero" test
```

Результати ізольованого запуску:

| Версія | Expected result | Actual result | Результат |
|---|---:|---:|---|
| v1 | 0.00 грн | 0.00 грн | Passed |
| v2 | 0.00 грн | 120.00 грн | Failed |

У v2 тест завершується помилкою `expected: <0.00> but was: <120.00>`. Таким чином, однаковий тест підтверджує різну поведінку двох версій на граничному значенні 1500.00 грн.

### Кроки відтворення

1. Відкрити Maven-проєкт відповідної версії: `code/modules/shopline/v1` або `code/modules/shopline/v2`.
2. Створити екземпляр `DiscountCalculator`.
3. Викликати `shippingFee(new BigDecimal("1500.00"))`.
4. Повторити ті самі дії для другої версії та порівняти результати.

### Фактичний результат

- v1 повертає `0.00` грн.
- v2 повертає `120.00` грн.

Причина — зміна оператора `>=` на `>` при незмінному значенні `FREE_SHIPPING_FROM = 1500`.

### Очікуваний результат

Для суми рівно **1500.00 грн** метод `shippingFee` має повертати **0.00 грн** відповідно до контракту v1 та Javadoc методу, який визначає безкоштовну доставку для суми не меншої за 1500 грн, включно з граничним значенням.

### Повний прогін Surefire — 10.12.2026

Після додавання граничного тесту виконано повний прогін JUnit-набору для обох версій.

| Версія | Tests run | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| v1 | 61 | 14 | 0 | 0 |
| v2 | 61 | 6 | 0 | 0 |

У загальну кількість входять 2 допоміжні тести `ExampleTest`; без них — 59 тестових запусків у кожній версії. Нова перевірка `shippingFee_at1500BoundaryReturnsZero` включена до повних Surefire-звітів: вона Passed у v1 та Failed у v2.

Повні звіти збережені в репозиторії:

- `docs/sprint5/surefire-v1/`
- `docs/sprint5/surefire-v2/`

### Пов'язаний дефект

- [BUG-017 / Issue #27](https://github.com/vladyslavplotko/shopline-qa-team2b/issues/27) — окреме зауваження щодо порогу безкоштовної доставки за бізнес-вимогою BL-60.
- [BUG-018 / Issue #38](https://github.com/vladyslavplotko/shopline-qa-team2b/issues/38) — регресійна зміна граничної умови v1/v2 для суми 1500.00 грн.
