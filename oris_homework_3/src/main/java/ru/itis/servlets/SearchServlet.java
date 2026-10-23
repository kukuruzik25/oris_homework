package ru.itis.servlets;

import ru.itis.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "qwerty007";
    private static final String DB_URL = "jdbc:postgresql://localhost:6435/testdb_11_504";

    private static final String SQL_SELECT_GENDER = "SELECT * FROM users WHERE gender = ?";
    private static final String SQL_SELECT_PHONE_NUMBER = "SELECT * FROM users WHERE phone_number = ?";
    private static final String SQL_SELECT_EMAIL = "SELECT * FROM users WHERE email = ?";

    @Override
    public void init() throws  ServletException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new ServletException("Не удалось загрузить драйвер",e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/jsp/search.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String gender = request.getParameter("gender");

        String phone_number = request.getParameter("phone_number");
        String email = request.getParameter("email");

        String sql = null;
        String value = null;

        if (gender != null) {
            sql = SQL_SELECT_GENDER;
            value = gender;
        } else if (phone_number != null) {
            sql = SQL_SELECT_PHONE_NUMBER;
            value = phone_number;
        } else if (email != null) {
            sql = SQL_SELECT_EMAIL;
            value = email;
        }

        if  (sql != null) {
            List<User> users = new ArrayList<>();
            try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, value);
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    while (resultSet.next()) {
                        User user = User.builder()
                                .id(resultSet.getLong("id"))
                                .firstName(resultSet.getString("first_name"))
                                .lastName(resultSet.getString("last_name"))
                                .age(resultSet.getInt("age"))
                                .email(resultSet.getString("email"))
                                .phoneNumber(resultSet.getString("phone_number"))
                                .gender(resultSet.getString("gender"))
                                .build();

                        users.add(user);
                    }
                    System.out.println("Найдено пользователей: " + users.size());
                }
            } catch (SQLException e) {
                throw new ServletException("Ошибка при поиске пользователей в БД", e);
            }

            request.setAttribute("users", users);
        }
        request.getRequestDispatcher("/jsp/users.jsp").forward(request, response);
    }
}
