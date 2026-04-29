<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Library – Books</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/views/style.css">
</head>
<body>

<nav>
    <span class="brand">📚 Library Manager</span>
    <a href="${pageContext.request.contextPath}/books"   class="active">Books</a>
    <a href="${pageContext.request.contextPath}/authors">Authors</a>
</nav>

<div class="container">

    <div class="page-header">
        <h2>All Books</h2>
        <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">+ Add Book</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">${errorMessage}</div>
    </c:if>

    <div class="card">
        <c:choose>
            <c:when test="${empty bookAuthors}">
                <p style="color:#777;text-align:center;padding:2rem">No books found. Add one!</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Title</th>
                            <th>Genre</th>
                            <th>Year</th>
                            <th>ISBN</th>
                            <th>Author</th>
                            <th>Nationality</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="ba" items="${bookAuthors}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td><strong>${ba.bookTitle}</strong></td>
                                <td>${ba.genre}</td>
                                <td>${ba.publishedYear}</td>
                                <td>${ba.isbn}</td>
                                <td>${ba.authorName}</td>
                                <td>${ba.nationality}</td>
                                <td class="actions">
                                    <a href="${pageContext.request.contextPath}/books/edit/${ba.bookId}"
                                       class="btn btn-warning">Edit</a>
                                    <form action="${pageContext.request.contextPath}/books/delete/${ba.bookId}"
                                          method="post"
                                          onsubmit="return confirm('Delete this book?');">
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
