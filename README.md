# User CRUD (Hibernate)

Консольное приложение для работы с таблицей пользователей в MySQL через Hibernate.

## Технологии
- Java 17+
- Maven
- MySQL
- Hibernate 5 (настройка через Java, без XML)
- JUnit 4

## Архитектура
- `model/User` — сущность пользователя
- `dao/UserHibernateDaoImpl` — работа с БД через Hibernate
- `dao/UserDaoJDBCImpl` — предыдущая реализация на JDBC
- `service/UserServiceImpl` — сервисный слой, использует Hibernate-DAO
- `util/Util` — настройка подключения к БД и SessionFactory

## Запуск
1. Установить и запустить MySQL Server (порт 3306).
2. Задать переменные окружения:
    - `DB_USER` — пользователь БД
    - `DB_PASSWORD` — пароль
3. Запустить `Main` — база `users_db` создастся автоматически.
4. Тесты: запустить `UserServiceTest`.