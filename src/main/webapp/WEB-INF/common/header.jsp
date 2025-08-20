<%--
  Created by IntelliJ IDEA.
  User: qwert
  Date: 2025/7/21
  Time: 00:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header>
    <div class="header-content">
        <h2>Operation Oracle</h2>
        <nav>
            <c:if test="${not empty sessionScope.loggedInUser}">
                <span>Welcome, <c:out value="${sessionScope.loggedInUser.username}"/>!</span>
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </c:if>
        </nav>
    </div>
</header>
