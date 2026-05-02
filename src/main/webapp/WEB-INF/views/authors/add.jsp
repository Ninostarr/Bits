<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core"   %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Author – Library MS</title>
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
        <h1><span class="icon">👤</span> Add New Author</h1>
        <a href="${pageContext.request.contextPath}/authors" class="btn btn-outline">← Back</a>
    </div>

    <!-- Error from service layer -->
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <div class="card">
        <h2>Author Details</h2>

        <%-- Spring form tag binds to the 'author' model attribute --%>
        <form:form action="${pageContext.request.contextPath}/authors/add"
                   method="post" modelAttribute="author">

            <div class="form-group">
                <label for="name">Full Name <span class="required">*</span></label>
                <form:input path="name" id="name" cssClass="form-control"
                            placeholder="e.g. Gabriel García Márquez"/>
                <form:errors path="name" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="email">Email Address <span class="required">*</span></label>
                <form:input path="email" id="email" cssClass="form-control"
                            type="email" placeholder="e.g. author@email.com"/>
                <form:errors path="email" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="nationality">Nationality <span class="required">*</span></label>
                <form:input path="nationality" id="nationality" cssClass="form-control"
                            placeholder="e.g. Colombian"/>
                <form:errors path="nationality" cssClass="field-error"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">💾 Save Author</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-outline">
                    Cancel
                </a>
            </div>

        </form:form>
    </div>

</main>
</body>
</html>
