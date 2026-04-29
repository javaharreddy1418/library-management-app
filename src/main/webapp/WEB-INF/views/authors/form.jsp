<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${editMode ? 'Edit' : 'Add'} Author – Library</title>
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
        <h2>${editMode ? 'Edit Author' : 'Add New Author'}</h2>
    </div>

    <div class="card" style="max-width:480px">
        <form:form method="post"
                   action="${pageContext.request.contextPath}/authors${editMode ? '/edit/'.concat(author.id) : ''}"
                   modelAttribute="author">

            <div class="form-group">
                <label for="name">Name *</label>
                <form:input path="name" id="name" placeholder="Full name of the author"/>
                <form:errors path="name" cssClass="error-msg"/>
            </div>

            <div class="form-group">
                <label for="nationality">Nationality</label>
                <form:input path="nationality" id="nationality" placeholder="e.g. British, American"/>
            </div>

            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <form:input path="birthYear" id="birthYear" type="number"
                            placeholder="e.g. 1965"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${editMode ? 'Update Author' : 'Save Author'}
                </button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

</body>
</html>
