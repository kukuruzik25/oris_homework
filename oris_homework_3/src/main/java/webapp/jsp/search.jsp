<%--
  Created by IntelliJ IDEA.
  User: pupik
  Date: 23.10.2026
  Time: 20:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Search</title>
</head>
<body>
    <h1>Поиск пользователей</h1>

    <h2>Поиск по полу</h2>
    <form action="${pageContext.request.contextPath}/search" method="POST">
        <select name="gender">
            <option value="Женский">Женский</option>
            <option value="Мужской">Мужской</option>
            <option value="Другой">Другой</option>
        </select>
        <input type="submit" value="Search">
    </form>

    <h2>Поиск по номеру телефона</h2>
    <form action="${pageContext.request.contextPath}/search" method="POST">
        <input type="text" name="phone_number" placeholder="Введите номер">
        <input type="submit" value="Search">
    </form>

    <h2>Поиск по email</h2>
    <form action="${pageContext.request.contextPath}/search" method="POST">
        <input type="email" name="email" placeholder="Введите email">
        <input type="submit" value="Search">
    </form>
</body>
</html>
