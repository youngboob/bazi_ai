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
    <title>Operation Oracle - Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
    <h1>Login to Operation Oracle</h1>
    <c:if test="${param.error eq 'true'}">
        <p class="error">Invalid username or password.</p>
    </c:if>
    <c:if test="${param.success eq 'true'}">
        <p class="success">Registration successful! Please log in.</p>
    </c:if>
    <form action="login" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required>
        <button type="submit">Login</button>
    </form>
    <p>Don't have an account? <a href="register.jsp">Register here</a></p>
</div>
</body>
</html>