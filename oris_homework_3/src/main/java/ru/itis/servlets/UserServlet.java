package ru.itis.servlets;

import ru.itis.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private List<User> users;

    @Override
    public void init() throws ServletException {
        users = new ArrayList<>();

        User userOne = User.builder()
                .id(1L)
                .firstName("Alisa")
                .lastName("Tsyb")
                .age(14)
                .build();

        User userTwo = User.builder()
                .id(2L)
                .firstName("Daria")
                .lastName("Tsyb")
                .age(19)
                .build();

        User userThree = User.builder()
                .id(3L)
                .firstName("Leo")
                .lastName("Tsyb")
                .age(8)
                .build();

        User userFour = User.builder()
                .id(4L)
                .firstName("Loki")
                .lastName("Tsyb")
                .age(4)
                .build();

        users.add(userOne);
        users.add(userTwo);
        users.add(userThree);
        users.add(userFour);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("usersForJsp", users);
        request.getRequestDispatcher("/jsp/users.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        super.doPost(request, response);
    }

}
