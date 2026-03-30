<%@ include file="header.jsp" %>

<div class="card">
    <div class="card-header">
        <h3 class="mb-0">
            <i class="fas fa-cubes me-2"></i>Liste des Produits
            <span class="badge bg-light text-dark ms-2">${totalProducts} produit(s)</span>
        </h3>
    </div>
    <div class="card-body">
        <div class="row mb-3">
            <div class="col-md-6">
                <a href="${pageContext.request.contextPath}/product-form" class="btn btn-success">
                    <i class="fas fa-plus-circle me-2"></i>Ajouter un produit
                </a>
                <a href="${pageContext.request.contextPath}/products?lowStock=true" class="btn btn-warning ms-2">
                    <i class="fas fa-exclamation-triangle me-2"></i>Stock faible
                </a>
            </div>
            <div class="col-md-6">
                <form action="${pageContext.request.contextPath}/products" method="get" class="d-flex">
                    <input type="text" name="keyword" class="form-control me-2"
                           placeholder="Rechercher par nom ou description..." value="${keyword}">
                    <button type="submit" class="btn btn-primary">
                        <i class="fas fa-search"></i>
                    </button>
                </form>
            </div>
        </div>

        <div class="alert alert-info">
            <i class="fas fa-chart-line me-2"></i>
            <strong>Valeur totale de l'inventaire :</strong>
            <fmt:formatNumber value="${totalInventoryValue}" type="currency" currencySymbol="€"/>
        </div>

        <div class="table-responsive">
            <table class="table table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>SKU</th>
                        <th>Nom</th>
                        <th>Catégorie</th>
                        <th>Prix</th>
                        <th>Stock</th>
                        <th>Disponibilité</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="product" items="${products}">
                        <tr>
                            <td>${product.id}</td>
                            <td><code>${product.sku}</code></td>
                            <td><strong>${product.name}</strong><br>
                                <small class="text-muted">${product.description}</small>
                            </td>
                            <td><span class="badge bg-info">${product.category}</span></td>
                            <td class="fw-bold text-primary">
                                <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="€"/>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${product.stockQuantity <= 5}">
                                        <span class="badge bg-danger">${product.stockQuantity} (Critique)</span>
                                    </c:when>
                                    <c:when test="${product.stockQuantity <= 20}">
                                        <span class="badge bg-warning text-dark">${product.stockQuantity}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-success">${product.stockQuantity}</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${product.isAvailable && product.stockQuantity > 0}">
                                        <span class="badge bg-success">Disponible</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Indisponible</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/product-form?action=edit&id=${product.id}"
                                   class="btn btn-primary btn-sm" title="Modifier">
                                    <i class="fas fa-edit"></i>
                                </a>
                                <a href="${pageContext.request.contextPath}/delete-product?id=${product.id}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce produit ?')"
                                   title="Supprimer">
                                    <i class="fas fa-trash"></i>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty products}">
                        <tr>
                            <td colspan="8" class="text-center text-muted py-4">
                                <i class="fas fa-box-open fa-2x mb-2 d-block"></i>
                                Aucun produit trouvé
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>