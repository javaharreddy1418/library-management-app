<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Library – Authors</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/views/style.css">
</head>
<body>

<nav>
    <span class="brand">📚 Library Manager</span>
    <a href="${pageContext.request.contextPath}/books">Books</a>
    <a href="${pageContext.request.contextPath}/authors" class="active">Authors</a>
</nav>

<div class="container">

    <div class="page-header">
        <h2>All Authors</h2>
        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-primary">+ Add Author</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div class="card">
        <c:choose>
            <c:when test="${empty authors}">
                <p style="color:#777;text-align:center;padding:2rem">No authors found. Add one!</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Nationality</th>
                            <th>Birth Year</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="author" items="${authors}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td><strong>${author.name}</strong></td>
                                <td>${author.nationality}</td>
                                <td>${author.birthYear}</td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/authors/edit/${author.id}"
                                       class="btn btn-warning">Edit</a>
                                    <form action="${pageContext.request.contextPath}/authors/delete/${author.id}"
                                          method="post"
                                          onsubmit="return confirm('Delete this author? All their books will also be removed.');">
                                        <button type="submit" class="btn btn-danger">Delete</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</div>

</body>
</html>
