<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Accueil - Gestion d'Inventaire</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .welcome-card {
            background: white;
            border-radius: 20px;
            box-shadow: 0 20px 40px rgba(0,0,0,0.2);
            overflow: hidden;
        }
        .card-header-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 2rem;
            text-align: center;
        }
        .card-header-custom h1 {
            font-size: 2.5rem;
            margin-bottom: 0.5rem;
        }
        .card-body-custom {
            padding: 2rem;
        }
        .feature-card {
            transition: transform 0.3s ease;
            border: none;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
        }
        .feature-card:hover {
            transform: translateY(-5px);
        }
        .btn-custom {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 12px 30px;
            border-radius: 30px;
            font-weight: bold;
            transition: transform 0.3s ease;
        }
        .btn-custom:hover {
            transform: scale(1.05);
            color: white;
        }
        .stats {
            background: #f8f9fa;
            border-radius: 10px;
            padding: 15px;
            text-align: center;
        }
        .stats-number {
            font-size: 2rem;
            font-weight: bold;
            color: #667eea;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-10">
                <div class="welcome-card">
                    <div class="card-header-custom">
                        <h1><i class="fas fa-boxes me-3"></i>Gestion d'Inventaire</h1>
                        <p class="mb-0">Application développée avec Jakarta EE, Hibernate et DAO générique</p>
                    </div>
                    <div class="card-body-custom">
                        <div class="row text-center mb-4">
                            <div class="col-md-6">
                                <div class="stats">
                                    <div class="stats-number" id="userCount">-</div>
                                    <div class="text-muted">Utilisateurs enregistrés</div>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="stats">
                                    <div class="stats-number" id="productCount">-</div>
                                    <div class="text-muted">Produits en inventaire</div>
                                </div>
                            </div>
                        </div>

                        <div class="row mt-4">
                            <div class="col-md-6 mb-4">
                                <div class="card feature-card h-100">
                                    <div class="card-body text-center">
                                        <i class="fas fa-users fa-3x text-primary mb-3"></i>
                                        <h4>Gestion des Utilisateurs</h4>
                                        <p class="text-muted">Créez, modifiez et gérez les utilisateurs de l'application.</p>
                                        <a href="${pageContext.request.contextPath}/users" class="btn btn-custom">
                                            <i class="fas fa-arrow-right me-2"></i>Accéder
                                        </a>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-6 mb-4">
                                <div class="card feature-card h-100">
                                    <div class="card-body text-center">
                                        <i class="fas fa-cubes fa-3x text-success mb-3"></i>
                                        <h4>Gestion des Produits</h4>
                                        <p class="text-muted">Gérez l'inventaire, suivez les stocks et les prix.</p>
                                        <a href="${pageContext.request.contextPath}/products" class="btn btn-custom">
                                            <i class="fas fa-arrow-right me-2"></i>Accéder
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <hr class="my-4">

                        <div class="text-center">
                            <p class="text-muted mb-0">
                                <i class="fas fa-code me-2"></i>Développé par <strong>Asma</strong> |
                                <i class="fas fa-database me-2 ms-2"></i>Hibernate ORM |
                                <i class="fas fa-layer-group me-2 ms-2"></i>DAO Générique
                            </p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Charger les statistiques via AJAX
        fetch('${pageContext.request.contextPath}/api/stats')
            .then(response => response.json())
            .then(data => {
                document.getElementById('userCount').textContent = data.userCount || 0;
                document.getElementById('productCount').textContent = data.productCount || 0;
            })
            .catch(error => console.log('Statistiques non disponibles'));
    </script>
</body>
</html>