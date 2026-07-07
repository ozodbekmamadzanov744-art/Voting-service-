<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результаты голосования</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="d-flex flex-column min-vh-100 bg-light">
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="/">Сервис Голосования</a>
            <div class="navbar-nav">
                <a class="nav-link" href="/">Главная</a>
                <a class="nav-link active" href="/votes">Результаты</a>
            </div>
        </div>
    </nav>

    <main class="container my-5 flex-grow-1">
        <h1 class="text-center mb-5">Результаты голосования</h1>
        <div class="row row-cols-1 row-cols-md-3 g-4 justify-content-center">
            <#list candidates as candidate>
                <#assign isLeader = (maxVotes > 0 && candidate.votes == maxVotes)>
                <div class="col" style="max-width: 300px;">
                    <div class="card h-100 text-center shadow-sm <#if isLeader>border-success border-4</#if>">
                        <#if isLeader>
                            <div class="card-header bg-success text-white fw-bold">
                                Лидер гонки
                            </div>
                        </#if>
                        <img src="${candidate.photoPath}" class="card-img-top p-2 rounded" alt="${candidate.name}" style="height: 200px; object-fit: contain;">
                        <div class="card-body">
                            <h5 class="card-title">${candidate.name}</h5>
                            <div class="mt-3">
                                <#if totalVotes gt 0>
                                    <#assign pct = (candidate.votes * 100.0) / totalVotes>
                                    <span class="fs-4 fw-bold text-dark">${pct?string("0.0")}%</span>
                                <#else>
                                    <span class="fs-4 fw-bold text-muted">0.0%</span>
                                </#if>
                            </div>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
        <div class="text-center mt-5">
            <a href="/" class="btn btn-primary btn-lg">Вернуться к голосованию</a>
        </div>
    </main>

    <footer class="bg-dark text-white text-center py-3 mt-auto">
        <div class="container">
            <p class="mb-0">&copy; 2026 Сервис Голосования. Все права защищены.</p>
        </div>
    </footer>
</body>
</html>