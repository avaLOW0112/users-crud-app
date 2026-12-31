package jm.task.core.jdbc.util;
import jm.task.core.jdbc.model.User;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    private static final String URL =
            "jdbc:mysql://localhost:3306/users_db?createDatabaseIfNotExist=true&allowPublicKeyRetrieval=true";
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    private static final String NO_CREDENTIALS = "Не заданы переменные окружения DB_USER и DB_PASSWORD";

    public static Connection getConnection() throws SQLException {
        if (USER == null || PASSWORD == null) {
            throw new SQLException(NO_CREDENTIALS);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            if (USER == null || PASSWORD == null) {
                throw new IllegalStateException(NO_CREDENTIALS);
            }
            Configuration configuration = new Configuration();

            // как подключиться к базе
            configuration.setProperty(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
            configuration.setProperty(Environment.URL, URL);
            configuration.setProperty(Environment.USER, USER);
            configuration.setProperty(Environment.PASS, PASSWORD);

            // на каком "диалекте" SQL говорить и показывать ли запросы
            configuration.setProperty(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
            configuration.setProperty(Environment.SHOW_SQL, "true");

            // какие классы являются таблицами
            configuration.addAnnotatedClass(User.class);

            sessionFactory = configuration.buildSessionFactory();
        }
        return sessionFactory;
    }
}
