<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core"   %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Book – Library MS</title>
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
        <h1><span class="icon">📕</span> Add New Book</h1>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">← Back</a>
    </div>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <div class="card">
        <h2>Book Details</h2>

        <%--
          Note: authorId is submitted as a plain request parameter
          because the Book model attribute contains an Author object.
          The controller reads @RequestParam("authorId") separately.
        --%>
        <form:form action="${pageContext.request.contextPath}/books/add"
                   method="post" modelAttribute="book">

            <div class="form-group">
                <label for="title">Title <span class="required">*</span></label>
                <form:input path="title" id="title" cssClass="form-control"
                            placeholder="e.g. One Hundred Years of Solitude"/>
                <form:errors path="title" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="genre">Genre <span class="required">*</span></label>
                <form:input path="genre" id="genre" cssClass="form-control"
                            placeholder="e.g. Magical Realism"/>
                <form:errors path="genre" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="publishedYear">Published Year <span class="required">*</span></label>
                <form:input path="publishedYear" id="publishedYear" cssClass="form-control"
                            type="number" placeholder="e.g. 1967"/>
                <form:errors path="publishedYear" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="authorId">Author <span class="required">*</span></label>
                <select name="authorId" id="authorId" class="form-control" required>
                    <option value="">-- Select an Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}">${a.name} (${a.nationality})</option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">💾 Save Book</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">
                    Cancel
                </a>
            </div>

        </form:form>
    </div>

</main>
</body>
</html>
