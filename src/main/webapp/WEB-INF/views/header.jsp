<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion d'Inventaire - Asma</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            background-color: #f5f7fa;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }
        .navbar-brand {
            font-weight: bold;
            font-size: 1.5rem;
        }
        .main-content {
            flex: 1;
        }
        .card {
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            border: none;
            border-radius: 10px;
        }
        .card-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 10px 10px 0 0 !important;
            font-weight: bold;
        }
        .btn-primary {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
        }
        .btn-primary:hover {
            transform: translateY(-1px);
            box-shadow: 0 4px 8px rgba(0,0,0,0.2);
        }
        .alert {
            border-radius: 8px;
        }
        footer {
            background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
            margin-top: auto;
        }
        .table {
            background: white;
            border-radius: 8px;
            overflow: hidden;
        }
        .table thead {
            background: #343a40;
            color: white;
        }
        .badge-stock {
            padding: 5px 10px;
            border-radius: 20px;
        }
        .badge-stock-low {
            background-color: #dc3545;
            color: white;
        }
        .badge-stock-medium {
            background-color: #ffc107;
            color: #333;
        }
        .badge-stock-high {
            background-color: #28a745;
            color: white;
        }
    </style>
</head>
<body>

<header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-boxes me-2"></i>Gestion d'Inventaire
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-users me-1"></i>Utilisateurs
                        </a>
                        <div class="dropdown-menu">
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/users">
                                <i class="fas fa-list me-2"></i>Liste des utilisateurs
                            </a>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/user-form">
                                <i class="fas fa-user-plus me-2"></i>Ajouter un utilisateur
                            </a>
                        </div>
                    </li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="productDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-cube me-1"></i>Produits
                        </a>
                        <div class="dropdown-menu">
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/products">
                                <i class="fas fa-list me-2"></i>Liste des produits
                            </a>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/product-form">
                                <i class="fas fa-plus-circle me-2"></i>Ajouter un produit
                            </a>
                        </div>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
</header>

<div class="container main-content mt-4">
    <!-- Affichage des messages de succès ou d'erreur -->
    <c:if test="${not empty param.success}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <i class="fas fa-check-circle me-2"></i>
            <c:choose>
                <c:when test="${param.success == 'created'}">Opération créée avec succès !</c:when>
                <c:when test="${param.success == 'updated'}">Opération mise à jour avec succès !</c:when>
                <c:when test="${param.success == 'deleted'}">Opération supprimée avec succès !</c:when>
                <c:otherwise>Opération réussie !</c:otherwise>
            </c:choose>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <i class="fas fa-exclamation-triangle me-2"></i>
            <c:choose>
                <c:when test="${param.error == 'invalid_id'}">ID invalide !</c:when>
                <c:when test="${param.error == 'missing_id'}">ID manquant !</c:when>
                <c:when test="${param.error == 'user_not_found'}">Utilisateur non trouvé !</c:when>
                <c:when test="${param.error == 'product_not_found'}">Produit non trouvé !</c:when>
                <c:otherwise>Une erreur est survenue !</c:otherwise>
            </c:choose>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            <i class="fas fa-exclamation-triangle me-2"></i>${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>