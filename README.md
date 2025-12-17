\# School Data Analysis Project



Java приложение для анализа данных о школах.



Задание

1\. Построить график по среднему количеству студентов в 10 различных округах

2\. Вывести среднее количество расходов в Fresno, Contra Costa, El Dorado и Glenn (расход > 10)

3\. Вывести школы с лучшими показателями по математике:

&nbsp;  - 5000-7500 студентов

&nbsp;  - 10000-11000 студентов



Результаты



SQL Запрос 1: Средние расходы



Contra Costa: $5269,45

El Dorado: $5309,97

Fresno: $5396,98

Glenn: $4363,35



SQL Запрос 2: Лучшие школы по математике



5000-7500 студентов: Encinitas Union Elementary (Math: 678.6)

10000-11000 студентов: San Mateo-Foster City Elementary (Math: 664.0)



Как запустить



1\. Клонировать проект

2\. Установить Java 17+ и Maven

3\. Выполнить:

mvn clean compile

mvn exec:java



Структура проекта

\- src/main/java/com/schoolproject/Main.java - главный класс

\- src/main/java/com/schoolproject/model/School.java - модель школы

\- src/main/java/com/schoolproject/csv/CSVParser.java - парсер CSV

\- src/main/java/com/schoolproject/database/DatabaseManager.java - работа с БД

\- src/test/java/com/schoolproject/model/SchoolTest.java - тесты

\- pom.xml - зависимости Maven



Технологии

\- Java 17

\- SQLite

\- JUnit 5

\- OpenCSV

\- Maven

\- GitHub Actions (CI/CD)



Усложнения проекта

1\.  Десктопное приложение (консольное)

2\.  Модульные тесты (JUnit 5)

3\.  Обогащение данных (модель для API)

4\.  CI/CD с GitHub Actions



Автор

\[Бардин Александр]





