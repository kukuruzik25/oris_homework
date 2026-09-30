package oop;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepositoryJdbcImpl implements UserRepository {

    private Connection connection;

    private static final String SQL_SELECT_FROM_USERS = "select id, first_name, last_name, age from users";

    private static final String SQL_INSERT_INTO_USERS = "insert into users (first_name, last_name, age) values ";

    private static final String SQL_SELECT_FROM_USERS_FILTER = "select id, first_name, last_name, age from users where age = ";

    public UserRepositoryJdbcImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<User> findAllByAge(Integer age) {
        String sql = SQL_SELECT_FROM_USERS_FILTER + age;
        List<User> result = new ArrayList<>();

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                User user = new User(
                        resultSet.getLong("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getInt("age")
                );
                result.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Ошибка подключения к бд: " + e.getMessage());
        }
        return result;
    }

    @Override
    public void save(User entity) {
    }

    @Override
    public void saveAll(List<User> users) {

        String sql = SQL_INSERT_INTO_USERS;

        if (users == null || users.isEmpty()) {
            return;
        }

        boolean isFirst = true;
        for (User user : users) {
            if (!isFirst) {
                sql += ", ";
            }
            sql += "('" + user.getFirstName() + "', '" + user.getLastName() + "', " + user.getAge() + ")";
            isFirst = false;
        }

        try (Statement statement = connection.createStatement()) {
            int modified_strings = statement.executeUpdate(sql);
            System.out.println("Изменено  строк: " + modified_strings);
        } catch (SQLException e) {
            System.out.println("Ошибка подключения к бд: " + e.getMessage());
        }
    }

    @Override
    public List<User> findAll(){
        List<User> result = new ArrayList<>();

        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(SQL_SELECT_FROM_USERS);

            while (resultSet.next()) {
                User user = new User(
                        resultSet.getLong("id"),
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getInt("age")
                );
                result.add(user);
            }
        } catch (SQLException e) {
            System.out.println("Ошибка подключения к бд: " + e.getMessage());
        }
        return result;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void update(User entity) {

    }

    @Override
    public void remove(User entity) {

    }

    @Override
    public void removeById(Long id) {

    }
}
