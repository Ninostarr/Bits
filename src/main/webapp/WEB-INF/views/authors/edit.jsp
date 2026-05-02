<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core"   %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Author – Library MS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/css/styles.css">
</head>
<body>

<header class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/">📚 LibraryMS</a>
    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/authors" class="active">Authors</a>
        <a href="${pageContext.request.contextPath}/books">Books</a>
    </nav>
</header>

<main class="container">

    <div class="page-header">
        <h1><span class="icon">✏️</span> Edit Author</h1>
        <a href="${pageContext.request.contextPath}/authors" class="btn btn-outline">← Back</a>
    </div>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <div class="card">
        <h2>Update Author Details</h2>

        <form:form action="${pageContext.request.contextPath}/authors/edit/${author.id}"
                   method="post" modelAttribute="author">

            <div class="form-group">
                <label for="name">Full Name <span class="required">*</span></label>
                <form:input path="name" id="name" cssClass="form-control"/>
                <form:errors path="name" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="email">Email Address <span class="required">*</span></label>
                <form:input path="email" id="email" cssClass="form-control" type="email"/>
                <form:errors path="email" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="nationality">Nationality <span class="required">*</span></label>
                <form:input path="nationality" id="nationality" cssClass="form-control"/>
                <form:errors path="nationality" cssClass="field-error"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-accent">💾 Update Author</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-outline">
                    Cancel
                </a>
            </div>

        </form:form>
    </div>

    <!-- Books by this author -->
    <c:if test="${not empty author.books}">
        <div class="section-title">📚 Books by ${author.name}</div>
        <div class="card">
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr><th>#</th><th>Title</th><th>Genre</th><th>Year</th></tr>
                    </thead>
                    <tbody>
                        <c:forEach var="b" items="${author.books}" varStatus="loop">
                            <tr>
                                <td>${loop.index + 1}</td>
                                <td><strong>${b.title}</strong></td>
                                <td><span class="badge badge-blue">${b.genre}</span></td>
                                <td>${b.publishedYear}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </c:if>

</main>
</body>
</html>
