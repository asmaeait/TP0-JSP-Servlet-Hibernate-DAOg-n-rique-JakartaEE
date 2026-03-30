<%@ include file="header.jsp" %>

<div class="card">
    <div class="card-header">
        <h3 class="mb-0">
            <c:choose>
                <c:when test="${isEditMode}">
                    <i class="fas fa-edit me-2"></i>Modifier le produit
                </c:when>
                <c:otherwise>
                    <i class="fas fa-plus-circle me-2"></i>Ajouter un produit
                </c:otherwise>
            </c:choose>
        </h3>
    </div>
    <div class="card-body">
        <c:choose>
            <c:when test="${isEditMode}">
                <form action="${pageContext.request.contextPath}/update-product" method="post">
                    <input type="hidden" name="id" value="${product.id}">
            </c:when>
            <c:otherwise>
                <form action="${pageContext.request.contextPath}/create-product" method="post">
            </c:otherwise>
        </c:choose>

            <div class="row">
                <div class="col-md-8 mb-3">
                    <label for="name" class="form-label">
                        <i class="fas fa-tag me-1"></i>Nom du produit <span class="text-danger">*</span>
                    </label>
                    <input type="text" class="form-control" id="name" name="name"
                           value="${product.name}" required>
                </div>

                <div class="col-md-4 mb-3">
                    <label for="sku" class="form-label">
                        <i class="fas fa-barcode me-1"></i>SKU <span class="text-danger">*</span>
                    </label>
                    <input type="text" class="form-control" id="sku" name="sku"
                           value="${product.sku}" required>
                    <div class="form-text">Code unique du produit.</div>
                </div>
            </div>

            <div class="mb-3">
                <label for="description" class="form-label">
                    <i class="fas fa-align-left me-1"></i>Description
                </label>
                <textarea class="form-control" id="description" name="description" rows="3">${product.description}</textarea>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label for="category" class="form-label">
                        <i class="fas fa-folder me-1"></i>Catégorie
                    </label>
                    <select class="form-select" id="category" name="category">
                        <option value="Électronique" ${product.category == 'Électronique' ? 'selected' : ''}>Électronique</option>
                        <option value="Vêtements" ${product.category == 'Vêtements' ? 'selected' : ''}>Vêtements</option>
                        <option value="Alimentation" ${product.category == 'Alimentation' ? 'selected' : ''}>Alimentation</option>
                        <option value="Maison" ${product.category == 'Maison' ? 'selected' : ''}>Maison</option>
                        <option value="Autre" ${product.category == 'Autre' ? 'selected' : ''}>Autre</option>
                    </select>
                </div>

                <div class="col-md-6 mb-3">
                    <label for="price" class="form-label">
                        <i class="fas fa-euro-sign me-1"></i>Prix unitaire <span class="text-danger">*</span>
                    </label>
                    <input type="number" step="0.01" class="form-control" id="price" name="price"
                           value="${product.price}" required>
                </div>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label for="stockQuantity" class="form-label">
                        <i class="fas fa-boxes me-1"></i>Quantité en stock <span class="text-danger">*</span>
                    </label>
                    <input type="number" class="form-control" id="stockQuantity" name="stockQuantity"
                           value="${product.stockQuantity}" required>
                </div>

                <div class="col-md-6 mb-3">
                    <div class="form-check mt-4">
                        <input type="checkbox" class="form-check-input" id="isAvailable" name="isAvailable"
                               value="true" ${product.isAvailable != false ? 'checked' : ''}>
                        <label class="form-check-label" for="isAvailable">
                            <i class="fas fa-check-circle me-1"></i>Produit disponible à la vente
                        </label>
                    </div>
                </div>
            </div>

            <div class="mt-4">
                <button type="submit" class="btn btn-primary">
                    <i class="fas fa-save me-2"></i>
                    <c:choose>
                        <c:when test="${isEditMode}">Mettre à jour</c:when>
                        <c:otherwise>Enregistrer</c:otherwise>
                    </c:choose>
                </button>
                <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">
                    <i class="fas fa-times me-2"></i>Annuler
                </a>
            </div>
        </form>
    </div>
</div>

<%@ include file="footer.jsp" %>