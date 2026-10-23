package ru.itis.servlets;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;

@WebServlet("/save")
public class SaveServlet extends HttpServlet {

    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "qwerty007";
    private static final String DB_URL = "jdbc:postgresql://localhost:6435/testdb_11_504";

    private static final String SQL_INSERT = "INSERT INTO users (first_name, last_name, age, email, phone_number, gender) VALUES (?, ?, ?, ?, ?, ?)";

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
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement("SELECT count_users_for_add FROM app_settings");
             ResultSet resultSet = preparedStatement.executeQuery()) {
            if (resultSet.next()) {
                int count_users = resultSet.getInt("count_users_for_add");
                request.setAttribute("count_users", count_users);
                request.getRequestDispatcher("/jsp/save.jsp").forward(request, response);
            } else {
                throw new ServletException("Кол-во пользователей не задано");
            }
        } catch (SQLException e) {
            throw new ServletException("Ошибка при чтении кол-ва пользователей из БД", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        int countUsers = Integer.parseInt(request.getParameter("count_users"));

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
             PreparedStatement preparedStatement = connection.prepareStatement(SQL_INSERT)) {
            for (int i = 1; i <= countUsers; i++) {
                String firstName = request.getParameter("first_name_" + i);
                String lastName = request.getParameter("last_name_" + i);
                int age = Integer.parseInt(request.getParameter("age_" + i));
                String email = request.getParameter("email_" + i);
                String phoneNumber = request.getParameter("phone_number_" + i);
                String gender = request.getParameter("gender_" + i);

                preparedStatement.setString(1, firstName);
                preparedStatement.setString(2, lastName);
                preparedStatement.setInt(3, age);
                preparedStatement.setString(4, email);
                preparedStatement.setString(5, phoneNumber);
                preparedStatement.setString(6, gender);

                preparedStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new ServletException("Ошибка при сохранении пользователей в БД", e);
        }

        response.sendRedirect(request.getContextPath() + "/html/saved.html");
    }
}
