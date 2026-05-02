<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Books – Library MS</title>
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

    <!-- Flash messages -->
    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">✅ ${successMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-danger">⚠️ ${errorMsg}</div>
    </c:if>

    <!-- Page header -->
    <div class="page-header">
        <h1><span class="icon">📕</span> Books</h1>
        <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary">
            ＋ Add Book
        </a>
    </div>

    <!-- Search bar -->
    <form action="${pageContext.request.contextPath}/books" method="get" class="search-bar">
        <input type="text" name="keyword" class="form-control"
               placeholder="Search by title or author…"
               value="${keyword != null ? keyword : ''}">
        <button type="submit" class="btn btn-primary">🔍 Search</button>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-outline">Clear</a>
    </form>

    <!-- Books table (INNER JOIN result) -->
    <div class="card">
        <h2>
            All Books with Author Details
            <small style="font-size:.8rem;font-weight:400;color:var(--muted);">
                (INNER JOIN: Book ↔ Author)
            </small>
        </h2>

        <c:choose>
            <c:when test="${empty books}">
                <div class="no-results">
                    <div class="icon">📭</div>
                    <p>No books found.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Title</th>
                                <th>Genre</th>
                                <th>Year</th>
                                <th>Author</th>
                                <th>Nationality</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="dto" items="${books}" varStatus="loop">
                                <tr>
                                    <td>${loop.index + 1}</td>
                                    <td><strong>${dto.bookTitle}</strong></td>
                                    <td>
                                        <span class="badge badge-blue">${dto.genre}</span>
                                    </td>
                                    <td>${dto.publishedYear}</td>
                                    <td>${dto.authorName}</td>
                                    <td>
                                        <span class="badge badge-purple">${dto.nationality}</span>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/books/edit/${dto.bookId}"
                                           class="btn btn-accent btn-sm">✏️ Edit</a>
                                        <form action="${pageContext.request.contextPath}/books/delete/${dto.bookId}"
                                              method="post" style="display:inline;"
                                              onsubmit="return confirm('Delete this book?');">
                                            <button type="submit" class="btn btn-danger btn-sm">
                                                🗑 Delete
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <p style="margin-top:.8rem;font-size:.85rem;color:var(--muted);">
                    Showing ${books.size()} record(s)
                </p>
            </c:otherwise>
        </c:choose>
    </div>

</main>
</body>
</html>
