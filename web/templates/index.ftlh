<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Голосование за кандидатов</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex flex-column min-vh-100 bg-light">
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="/">Сервис Голосования</a>
            <div class="navbar-nav">
                <a class="nav-link active" href="/">Главная</a>
                <a class="nav-link" href="/votes">Результаты</a>
            </div>
        </div>
    </nav>

    <main class="container my-5 flex-grow-1">
        <h1 class="text-center mb-5">Выберите своего кандидата</h1>
        <div class="row row-cols-1 row-cols-md-3 g-4 justify-content-center">
            <#list candidates as candidate>
                <div class="col" style="max-width: 300px;">
                    <div class="card h-100 text-center shadow-sm">
                        <img src="${candidate.photoPath}" class="card-img-top p-2 rounded" alt="${candidate.name}" style="height: 200px; object-fit: contain;">
                        <div class="card-body d-flex flex-column">
                            <h5 class="card-title mb-4">${candidate.name}</h5>
                            <form action="/vote" method="post" class="mt-auto">
                                <input name="candidateId" type="hidden" value="${candidate.id}">
                                <button type="submit" class="btn btn-primary w-100">Голосовать</button>
                            </form>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
        <div class="text-center mt-5">
            <a href="/votes" class="btn btn-outline-dark btn-lg">Посмотреть текущие результаты</a>
        </div>
    </main>

    <footer class="bg-dark text-white text-center py-3 mt-auto">
        <div class="container">
            <p class="mb-0">&copy; 2026 Сервис Голосования. Все права защищены.</p>
        </div>
    </footer>
</body>
</html>