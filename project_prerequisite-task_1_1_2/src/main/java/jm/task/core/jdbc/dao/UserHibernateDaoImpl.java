package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class UserHibernateDaoImpl implements UserDao {

    @Override
    public void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "id BIGINT AUTO_INCREMENT PRIMARY KEY, "
                + "name VARCHAR(50) NOT NULL, "
                + "lastName VARCHAR(50) NOT NULL, "
                + "age TINYINT NOT NULL)";
        executeInTransaction(session -> session.createNativeQuery(sql).executeUpdate(),
                "Ошибка при создании таблицы: ");
    }

    @Override
    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS users";
        executeInTransaction(session -> session.createNativeQuery(sql).executeUpdate(),
                "Ошибка при удалении таблицы: ");
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        boolean saved = executeInTransaction(session -> session.save(new User(name, lastName, age)),
                "Ошибка при добавлении пользователя: ");
        if (saved) {
            System.out.println("User с именем " + name + " добавлен в базу данных");
        }
    }

    @Override
    public void removeUserById(long id) {
        executeInTransaction(session -> {
            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
            }
        }, "Ошибка при удалении пользователя: ");
    }

    @Override
    public List<User> getAllUsers() {
        try (Session session = Util.getSessionFactory().openSession()) {
            return session.createQuery("from User", User.class).list();
        } catch (Exception e) {
            System.out.println("Ошибка при получении пользователей: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public void cleanUsersTable() {
        String sql = "TRUNCATE TABLE users";
        executeInTransaction(session -> session.createNativeQuery(sql).executeUpdate(),
                "Ошибка при очистке таблицы: ");
    }

    private boolean executeInTransaction(Consumer<Session> action, String errorMessage) {
        try (Session session = Util.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                action.accept(session);
                transaction.commit();
                return true;
            } catch (RuntimeException e) {
                // откат выполняется, пока сессия ещё открыта
                transaction.rollback();
                throw e;
            }
        } catch (Exception e) {
            System.out.println(errorMessage + e.getMessage());
            return false;
        }
    }
}