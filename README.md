# Stellar Burgers — юнит-тесты

Откройте проект как Maven-проект в IntelliJ IDEA с JDK 11. Для запуска тестов и проверки покрытия выполните `mvn clean verify`. Отчёт JaCoCo находится в `target/site/jacoco/index.html`. Сборка проверяет 100% покрытия строк и ветвей класса `praktikum.Burger`.

Исходная заготовка — [yandex-praktikum/qa-java-project](https://github.com/yandex-praktikum/qa-java-project).

Параметризованные сценарии проверяют состав чека и расчёт цены, включая пустой список ингредиентов, нулевые и дробные цены. Если внешний репозиторий Maven недоступен, тесты и проверку JaCoCo можно запустить из локального кэша командой `mvn -o clean test jacoco:report jacoco:check@coverage`.
