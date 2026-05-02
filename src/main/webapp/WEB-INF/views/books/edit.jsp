<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core"   %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Book – Library MS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/css/styles.css">
</head>
<body>

<header class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/">📚 LibraryMS</a>
    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
        <a href="${pageContext.request.contextPath}/books" class="active">Books</a>
    </nav>
</header>

<main class="container">

    <div class="page-header">
        <h1><span class="icon">✏️</span> Edit Book</h1>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">← Back</a>
    </div>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <div class="card">
        <h2>Update Book Details</h2>

        <form:form action="${pageContext.request.contextPath}/books/edit/${book.id}"
                   method="post" modelAttribute="book">

            <div class="form-group">
                <label for="title">Title <span class="required">*</span></label>
                <form:input path="title" id="title" cssClass="form-control"/>
                <form:errors path="title" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="genre">Genre <span class="required">*</span></label>
                <form:input path="genre" id="genre" cssClass="form-control"/>
                <form:errors path="genre" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="publishedYear">Published Year <span class="required">*</span></label>
                <form:input path="publishedYear" id="publishedYear"
                            cssClass="form-control" type="number"/>
                <form:errors path="publishedYear" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="authorId">Author <span class="required">*</span></label>
                <select name="authorId" id="authorId" class="form-control" required>
                    <option value="">-- Select an Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}"
                            ${book.author != null && book.author.id == a.id ? 'selected' : ''}>
                            ${a.name} (${a.nationality})
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-accent">💾 Update Book</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">
                    Cancel
                </a>
            </div>

        </form:form>
    </div>

</main>
</body>
</html>
