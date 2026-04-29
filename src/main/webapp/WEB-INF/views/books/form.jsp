<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${editMode ? 'Edit' : 'Add'} Book – Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/views/style.css">
</head>
<body>

<nav>
    <span class="brand">📚 Library Manager</span>
    <a href="${pageContext.request.contextPath}/books">Books</a>
    <a href="${pageContext.request.contextPath}/authors">Authors</a>
</nav>

<div class="container">
    <div class="page-header">
        <h2>${editMode ? 'Edit Book' : 'Add New Book'}</h2>
    </div>

    <div class="card" style="max-width:560px">
        <form:form method="post"
                   action="${pageContext.request.contextPath}/books${editMode ? '/edit/'.concat(book.id) : ''}"
                   modelAttribute="book">

            <div class="form-group">
                <label for="title">Title *</label>
                <form:input path="title" id="title" placeholder="Enter book title"/>
                <form:errors path="title" cssClass="error-msg"/>
            </div>

            <div class="form-group">
                <label for="genre">Genre</label>
                <form:input path="genre" id="genre" placeholder="e.g. Fiction, Science, History"/>
            </div>

            <div class="form-group">
                <label for="publishedYear">Published Year</label>
                <form:input path="publishedYear" id="publishedYear" type="number"
                            placeholder="e.g. 2001"/>
            </div>

            <div class="form-group">
                <label for="isbn">ISBN</label>
                <form:input path="isbn" id="isbn" placeholder="e.g. 978-0000000000"/>
            </div>

            <div class="form-group">
                <label for="authorId">Author *</label>
                <select name="authorId" id="authorId" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}"
                            ${book.author != null && book.author.id == a.id ? 'selected' : ''}>
                            ${a.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${editMode ? 'Update Book' : 'Save Book'}
                </button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

</body>
</html>
