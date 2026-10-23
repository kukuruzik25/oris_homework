<%--
  Created by IntelliJ IDEA.
  User: pupik
  Date: 23.10.2026
  Time: 16:02
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Save</title>
</head>
<body>
    <h1>Добавление пользователей</h1>

    <p>Количество пользователей для добавления: ${count_users}</p>

    <form action="${pageContext.request.contextPath}/save" method="POST">
        <input type="hidden" name="count_users" value="${count_users}">

    <c:forEach begin="1" end="${count_users}" var="i">
        <h2>Пользователь ${i}</h2>

        <label>Name: </label>
        <input type="text" name="first_name_${i}" required>
        <br>

        <label>Surname: </label>
        <input type="text" name="last_name_${i}">
        <br>

        <label>Age: </label>
        <input type="number" name="age_${i}">
        <br>

        <label>Email: </label>
        <input type="text" name="email_${i}" required>
        <br>

        <label>Phone number: </label>
        <input type="text" name="phone_number_${i}">
        <br>

        <label>Gender: </label>
        <select size="3" name="gender_${i}">
            <option value="Женский">Женский</option>
            <option value="Мужской">Мужской</option>
            <option value="Другой">Другой</option>
        </select>
    </c:forEach>
        <br><br>
        <input type="submit" value="Send">
    </form>
</body>
</html>
