<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/WEB-INF/css/styles.css">
</head>
<body>

<!-- Navbar -->
<header class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/">📚 LibraryMS</a>
    <nav>
        <a href="${pageContext.request.contextPath}/"         class="active">Home</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
        <a href="${pageContext.request.contextPath}/books">Books</a>
    </nav>
</header>

<main class="container">

    <!-- Hero -->
    <div class="hero">
        <h1>📖 Library Management System</h1>
        <p>Manage your authors and books collection in one place.</p>
        <div class="hero-actions">
            <a href="${pageContext.request.contextPath}/authors/add" class="btn btn-accent">
                ＋ Add Author
            </a>
            <a href="${pageContext.request.contextPath}/books/add" class="btn btn-outline"
               style="color:#fff;border-color:#fff;">
                ＋ Add Book
            </a>
        </div>
    </div>

    <!-- Quick links -->
    <div class="stats-row">
        <div class="stat-card">
            <a href="${pageContext.request.contextPath}/authors"
               style="text-decoration:none;color:inherit;">
                <div class="stat-value">👤</div>
                <div class="stat-label">Manage Authors</div>
                <div style="margin-top:.5rem;font-size:.85rem;color:#3b52a0;">
                    View · Add · Edit · Delete
                </div>
            </a>
        </div>
        <div class="stat-card accent">
            <a href="${pageContext.request.contextPath}/books"
               style="text-decoration:none;color:inherit;">
                <div class="stat-value">📕</div>
                <div class="stat-label">Manage Books</div>
                <div style="margin-top:.5rem;font-size:.85rem;color:#c07000;">
                    View · Add · Edit · Delete
                </div>
            </a>
        </div>
        <div class="stat-card" style="border-left-color:#2ecc71;">
            <a href="${pageContext.request.contextPath}/books?keyword="
               style="text-decoration:none;color:inherit;">
                <div class="stat-value" style="color:#2ecc71;">🔍</div>
                <div class="stat-label">Search Catalog</div>
                <div style="margin-top:.5rem;font-size:.85rem;color:#166534;">
                    Books + Authors join view
                </div>
            </a>
        </div>
    </div>

    <div class="card">
        <h2>About This Application</h2>
        <p style="color:var(--muted);line-height:1.7;">
            This Spring Boot application demonstrates full CRUD operations for
            <strong>Authors</strong> and <strong>Books</strong> using JPA/Hibernate,
            MySQL, Spring MVC, and JSP views. It includes a custom INNER JOIN JPQL query,
            form validation, exception handling, and unit tests.
        </p>
    </div>

</main>
</body>
</html>
