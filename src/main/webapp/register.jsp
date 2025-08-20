<%--
  Created by IntelliJ IDEA.
  User: qwert
  Date: 2025/7/21
  Time: 00:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Operation Oracle - Register</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>Register for Operation Oracle</h1>
    <c:if test="${param.error eq 'true'}">
        <p class="error">Registration failed. The username might already exist.</p>
    </c:if>
    <form action="register" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required>
        <label for="birth_date">Date of Birth:</label>
        <input type="date" id="birth_date" name="birth_date" required>
        <label for="birth_time">Time of Birth:</label>
        <input type="time" id="birth_time" name="birth_time" required>
        <button type="submit">Register</button>
    </form>
    <p>Already have an account? <a href="login.jsp">Login here</a></p>
</div>
</body>
</html>
