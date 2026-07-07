<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Кандидат не найден</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex flex-column min-vh-100 bg-light">
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="/">Сервис Голосования</a>
            <div class="navbar-nav">
                <a class="nav-link" href="/">Главная</a>
                <a class="nav-link" href="/votes">Результаты</a>
            </div>
        </div>
    </nav>

    <main class="container my-5 flex-grow-1">
        <div class="row justify-content-center">
            <div class="col-md-6 text-center">
                <div class="card shadow p-5 border-danger">
                    <h1 class="display-1 text-danger fw-bold">404</h1>
                    <h2 class="text-danger mb-3">Кандидат не найден</h2>
                    <p class="lead mb-4">Запрашиваемый вами кандидат отсутствует в списке. Пожалуйста, вернитесь на главную страницу и повторите выбор.</p>
                    <a href="/" class="btn btn-primary">Вернуться на главную</a>
                </div>
            </div>
        </div>
    </main>

    <footer class="bg-dark text-white text-center py-3 mt-auto">
        <div class="container">
            <p class="mb-0">&copy; 2026 Сервис Голосования. Все права защищены.</p>
        </div>
    </footer>
</body>
</html>