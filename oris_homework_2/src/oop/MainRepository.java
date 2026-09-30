package oop;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MainRepository {

    private static final String DB_USERNAME = "postgres";

    private static final String DB_PASSWORD = "qwerty007";

    private static final String DB_URL = "jdbc:postgresql://localhost:6435/testdb_11_504";

    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD)) {
            UserRepository userRepository = new UserRepositoryJdbcImpl(connection);

        List<User> userList = new ArrayList<>();
        userList.add(new User(null, "Дарья", "Цыб", 19));
        userList.add(new User(null, "Павел", "Кожевников", 19));
        userList.add(new User(null, "Панагушина", "Виктория", 52));
        userList.add(new User(null, "Николай", "Козлов", 67));
        userList.add(new User(null, "Алёна", "Осадчая", 19));
        userList.add(new User(null, "Алина", "Юсупова", 19));

        userRepository.saveAll(userList);

        List<User> foundUsers = userRepository.findAll();
        foundUsers.forEach(user ->
                System.out.println(user.getFirstName() + " " + user.getLastName() + " " + user.getAge())
        );

        } catch (SQLException e) {
            System.out.println("Ошибка подключения к бд: " + e.getMessage());
        }
    }
}
