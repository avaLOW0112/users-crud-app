# User CRUD (JDBC)

Консольное приложение для работы с таблицей пользователей в MySQL через JDBC.

## Технологии
- Java 17+
- Maven
- MySQL
- JDBC
- JUnit 4

## Архитектура
- `model/User` — сущность пользователя
- `dao/UserDaoJDBCImpl` — работа с БД через SQL-запросы
- `service/UserServiceImpl` — сервисный слой, использует DAO
- `util/Util` — настройка подключения к БД

## Запуск
1. Установить и запустить MySQL Server (порт 3306).
2. Задать переменные окружения:
    - `DB_USER` — пользователь БД
    - `DB_PASSWORD` — пароль
3. Запустить `Main` — база `users_db` создастся автоматически.
4. Тесты: запустить `UserServiceTest`.