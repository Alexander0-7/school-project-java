\# School Data Analysis Project



Java приложение для анализа данных о школах.



Задание

1. Построить график по среднему количеству студентов в 10 различных округах

2. Вывести среднее количество расходов в Fresno, Contra Costa, El Dorado и Glenn (расход > 10)

3. Вывести школы с лучшими показателями по математике:

&nbsp;  - 5000-7500 студентов

&nbsp;  - 10000-11000 студентов


Реализованные усложнения
1. Десктопное приложение с GUI
Загрузка данных из CSV - парсинг файла с 420 школами

Загрузка данных из базы данных - SQLite с 3-й нормальной формой

Отображение результатов - 3 графика JavaFX

2. Модульное тестирование
Покрытие кода unit-тестами - JUnit тесты для модели данных

Все тесты проходят успешно

3. Обогащение данных
Использование открытых API - интеграция с US Census Bureau API

Веб-скраппинг - получение рейтингов школ из интернета (Jsoup)

4. CI/CD и инструменты качества кода
Настройка непрерывной интеграции - GitHub Actions

Автоматическое тестирование - запуск тестов при каждом коммите

Статический анализ кода - Checkstyle и PMD


Результаты



SQL Запрос 1: Средние расходы



Contra Costa: $5269,45

El Dorado: $5309,97

Fresno: $5396,98

Glenn: $4363,35



SQL Запрос 2: Лучшие школы по математике



5000-7500 студентов: Encinitas Union Elementary (Math: 678.6)

10000-11000 студентов: San Mateo-Foster City Elementary (Math: 664.0)


API и веб-скраппинг демонстрация:

API Integration: California population: 39,538,223
Web Scraping: Encinitas Union Elementary rating: 9/10 (245 reviews)



Как запустить



# 1. Клонировать проект
git clone https://github.com/Alexander0-7/school-project-java.git
cd school-project-java

# 2. Собрать и запустить проект
mvn clean javafx:run

# 3. Альтернативный запуск
mvn clean compile exec:java

# 4. Запустить тесты
mvn test

# 5. Проверить статический анализ
mvn checkstyle:check
mvn pmd:check



Структура проекта

\- src/main/java/com/schoolproject/Main.java - главный класс

\- src/main/java/com/schoolproject/model/School.java - модель школы

\- src/main/java/com/schoolproject/csv/CSVParser.java - парсер CSV

\- src/main/java/com/schoolproject/database/DatabaseManager.java - работа с БД

\- src/test/java/com/schoolproject/model/SchoolTest.java - тесты

\- pom.xml - зависимости Maven

school-project-java/
.github/workflows/ci.yml          # CI/CD конфигурация
src/main/java/com/schoolproject/
    api/                          # Работа с API и веб-скраппинг
        ApiClient.java           # Интеграция с внешними API
        WebScraper.java          # Веб-скраппинг данных школ
        StateInfoService.java    # Обогащение данных
    visualization/               # Графики JavaFX
        ChartController.java     # 3 графика для визуализации
    csv/
        CSVParser.java          # Парсинг CSV файлов
    database/
        DatabaseManager.java    # Работа с SQLite БД
    model/
        School.java             # Модель данных школы
        Main.java                   # Главный класс приложения
    src/test/java/                   # Модульные тесты
        com/schoolproject/model/
            SchoolTest.java         # JUnit тесты
    src/main/resources/data/
        Школы.csv                   # Исходные данные (420 школ)
checkstyle.xml                  # Конфигурация статического анализа
pom.xml                         # Зависимости Maven
README.md                       # Документация

Технологии
Java 17 - основной язык разработки

JavaFX - графический интерфейс и визуализация

SQLite - встроенная база данных

Maven - управление зависимостями и сборка

JUnit 5 - модульное тестирование

Checkstyle & PMD - статический анализ кода

Jsoup - веб-скраппинг

OkHttp & Gson - работа с HTTP API

GitHub Actions - непрерывная интеграция


Автор

[Бардин Александр]





