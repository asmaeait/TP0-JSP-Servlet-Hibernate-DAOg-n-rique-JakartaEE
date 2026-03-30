<%@ include file="header.jsp" %>

<div class="card">
    <div class="card-header">
        <h3 class="mb-0">
            <c:choose>
                <c:when test="${isEditMode}">
                    <i class="fas fa-user-edit me-2"></i>Modifier l'utilisateur
                </c:when>
                <c:otherwise>
                    <i class="fas fa-user-plus me-2"></i>Ajouter un utilisateur
                </c:otherwise>
            </c:choose>
        </h3>
    </div>
    <div class="card-body">
        <c:choose>
            <c:when test="${isEditMode}">
                <form action="${pageContext.request.contextPath}/update-user" method="post">
                    <input type="hidden" name="id" value="${user.id}">
            </c:when>
            <c:otherwise>
                <form action="${pageContext.request.contextPath}/create-user" method="post">
            </c:otherwise>
        </c:choose>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label for="firstName" class="form-label">
                        <i class="fas fa-user me-1"></i>Prénom <span class="text-danger">*</span>
                    </label>
                    <input type="text" class="form-control" id="firstName" name="firstName"
                           value="${user.firstName}" required>
                </div>

                <div class="col-md-6 mb-3">
                    <label for="lastName" class="form-label">
                        <i class="fas fa-user me-1"></i>Nom <span class="text-danger">*</span>
                    </label>
                    <input type="text" class="form-control" id="lastName" name="lastName"
                           value="${user.lastName}" required>
                </div>
            </div>

            <div class="mb-3">
                <label for="email" class="form-label">
                    <i class="fas fa-envelope me-1"></i>Email <span class="text-danger">*</span>
                </label>
                <input type="email" class="form-control" id="email" name="email"
                       value="${user.email}" required>
                <div class="form-text">L'email servira d'identifiant de connexion.</div>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">
                    <i class="fas fa-lock me-1"></i>Mot de passe
                    <c:if test="${not isEditMode}"><span class="text-danger">*</span></c:if>
                </label>
                <input type="password" class="form-control" id="password" name="password"
                       ${not isEditMode ? 'required' : ''}>
                <c:if test="${isEditMode}">
                    <div class="form-text">Laissez vide pour conserver le mot de passe actuel.</div>
                </c:if>
            </div>

            <div class="mb-3">
                <label for="role" class="form-label">
                    <i class="fas fa-tag me-1"></i>Rôle
                </label>
                <select class="form-select" id="role" name="role">
                    <option value="USER" ${user.role == 'USER' ? 'selected' : ''}>Utilisateur standard</option>
                    <option value="ADMIN" ${user.role == 'ADMIN' ? 'selected' : ''}>Administrateur</option>
                </select>
            </div>

            <div class="mb-3">
                <div class="form-check">
                    <input type="checkbox" class="form-check-input" id="isActive" name="isActive"
                           value="true" ${user.isActive != false ? 'checked' : ''}>
                    <label class="form-check-label" for="isActive">
                        <i class="fas fa-check-circle me-1"></i>Compte actif
                    </label>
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
                <a href="${pageContext.request.contextPath}/users" class="btn btn-secondary">
                    <i class="fas fa-times me-2"></i>Annuler
                </a>
            </div>
        </form>
    </div>
</div>

<%@ include file="footer.jsp" %>