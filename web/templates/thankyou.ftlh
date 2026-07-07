<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Спасибо за ваш голос!</title>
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
                <div class="card shadow p-4">
                    <#if candidate??>
                        <h1 class="text-success mb-4">Спасибо за ваш голос!</h1>
                        <p class="lead">Вы проголосовали за кандидата:</p>
                        <div class="my-4">
                            <img src="${candidate.photoPath}" alt="${candidate.name}" class="img-thumbnail rounded" style="max-height: 200px;">
                            <h3 class="mt-2">${candidate.name}</h3>
                        </div>
                        <div class="alert alert-info">
                            <strong>${candidate.name}</strong> набрал(а) <strong>${percentage?string("0.0")}%</strong> от общего числа голосов.
                        </div>
                    <#else>
                        <h1 class="text-warning mb-4">Голос не найден</h1>
                        <p class="lead">Похоже, вы ещё не голосовали или срок действия сессии истёк.</p>
                        <a href="/" class="btn btn-primary">Вернуться на главную</a>
                    </#if>
                    <hr>
                    <a href="/votes" class="btn btn-outline-dark">Посмотреть все результаты</a>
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