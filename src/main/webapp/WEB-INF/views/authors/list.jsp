<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors – Library MS</title>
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

    <!-- Flash messages -->
    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">✅ ${successMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <!-- Page header -->
    <div class="page-header">
        <h1><span class="icon">👤</span> Authors</h1>
        <a href="${pageContext.request.contextPath}/authors/add" class="btn btn-primary">
            ＋ Add Author
        </a>
    </div>

    <!-- Authors table -->
    <div class="card">
        <h2>All Authors</h2>
        <c:choose>
            <c:when test="${empty authors}">
                <div class="no-results">
                    <div class="icon">👤</div>
                    <p>No authors found. Click <strong>Add Author</strong> to get started.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Nationality</th>
                                <th>Books</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="author" items="${authors}" varStatus="loop">
                                <tr>
                                    <td>${loop.index + 1}</td>
                                    <td><strong>${author.name}</strong></td>
                                    <td>${author.email}</td>
                                    <td>
                                        <span class="badge badge-blue">${author.nationality}</span>
                                    </td>
                                    <td>
                                        <span class="badge badge-green">${author.books.size()}</span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/authors/edit/${author.id}"
                                           class="btn btn-accent btn-sm">✏️ Edit</a>
                                        <form action="${pageContext.request.contextPath}/authors/delete/${author.id}"
                                              method="post" style="display:inline;"
                                              onsubmit="return confirm('Delete author ${author.name}?');">
                                            <button type="submit" class="btn btn-danger btn-sm">🗑 Delete</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- INNER JOIN result section -->
    <div class="section-title">🔗 Authors With Books (INNER JOIN Query)</div>
    <div class="card">
        <h2>Authors who have at least one book</h2>
        <c:choose>
            <c:when test="${empty joinResult}">
                <div class="alert alert-info">No matched records from the INNER JOIN.</div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Author Name</th>
                                <th>Nationality</th>
                                <th>Email</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="a" items="${joinResult}" varStatus="loop">
                                <tr>
                                    <td>${loop.index + 1}</td>
                                    <td><strong>${a.name}</strong></td>
                                    <td><span class="badge badge-purple">${a.nationality}</span></td>
                                    <td>${a.email}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

</main>
</body>
</html>
