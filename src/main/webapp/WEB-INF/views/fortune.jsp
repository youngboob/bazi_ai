<%--
  Created by IntelliJ IDEA.
  User: qwert
  Date: 2025/7/21
  Time: 00:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Your Fortune Awaits</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/common/header.jsp"/>
<div class="container">
    <h1>Reveal Your Destiny</h1>
    <p>Select your areas of interest and the language for your prophecy.</p>
    <form action="fortune" method="post">
        <fieldset>
            <legend>Choose areas of interest:</legend>
            <c:forEach var="interest" items="${['romance', 'career', 'money', 'health', 'family']}">
                <label>
                    <input type="checkbox" name="interests" value="${interest}" checked>
                    <c:out value="${interest.substring(0, 1).toUpperCase()}${interest.substring(1)}"/>
                </label><br>
            </c:forEach>
        </fieldset>
        <fieldset>
            <legend>Choose language for interpretation:</legend>
            <select name="language">
                <option value="English" selected>English</option>
                <option value="Chinese">Chinese</option>
                <option value="Japanese">Japanese</option>
            </select>
        </fieldset>
        <button type="submit">Reveal My Fortune</button>
    </form>
</div>
<jsp:include page="/WEB-INF/common/footer.jsp"/>
</body>
</html>
