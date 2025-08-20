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
    <title>Your Prophecy</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="/WEB-INF/common/header.jsp"/>
<div class="container result-container">
    <h1>Prophecy for <c:out value="${user.username}"/></h1>
    <div class="fortune-card">
        <h3>Your Foundational Poem</h3>
        <p class="poem-text">"<c:out value="${poem.poemText}"/>"</p>
        <p class="poem-category">Luck Category: <strong><c:out value="${poem.category}"/></strong></p>
    </div>
    <div class="fortune-card">
        <h3>Your Bazi (八字)</h3>
        <p class="bazi-text"><c:out value="${user.baziEightCharacters}"/></p>
    </div>
    <div class="fortune-card">
        <h3>AI-Powered Interpretation</h3>
        <pre class="interpretation-text"><c:out value="${interpretation}"/></pre>
    </div>
    <a href="fortune" class="button-link">Ask Another Question</a>
</div>
<jsp:include page="/WEB-INF/common/footer.jsp"/>
</body>
</html>
