<%@ include file="header.jsp" %>

<div class="card">
    <div class="card-header">
        <h3 class="mb-0">
            <i class="fas fa-users me-2"></i>Liste des Utilisateurs
            <span class="badge bg-light text-dark ms-2">${totalUsers} utilisateur(s)</span>
        </h3>
    </div>
    <div class="card-body">
        <div class="mb-3">
            <a href="${pageContext.request.contextPath}/user-form" class="btn btn-success">
                <i class="fas fa-user-plus me-2"></i>Ajouter un utilisateur
            </a>
        </div>

        <div class="table-responsive">
            <table class="table table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom complet</th>
                        <th>Prénom</th>
                        <th>Nom</th>
                        <th>Email</th>
                        <th>Rôle</th>
                        <th>Statut</th>
                        <th>Date création</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="user" items="${users}">
                        <tr>
                            <td>${user.id}</td>
                            <td><strong>${user.fullName}</strong></td>
                            <td>${user.firstName}</td>
                            <td>${user.lastName}</td>
                            <td><i class="fas fa-envelope me-1"></i>${user.email}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${user.role == 'ADMIN'}">
                                        <span class="badge bg-danger">ADMIN</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">USER</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${user.isActive}">
                                        <span class="badge bg-success">Actif</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Inactif</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td><fmt:formatDate value="${user.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/user-form?action=edit&id=${user.id}"
                                   class="btn btn-primary btn-sm" title="Modifier">
                                    <i class="fas fa-edit"></i>
                                </a>
                                <a href="${pageContext.request.contextPath}/delete-user?id=${user.id}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet utilisateur ?')"
                                   title="Supprimer">
                                    <i class="fas fa-trash"></i>
                                </a>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty users}">
                        <tr>
                            <td colspan="9" class="text-center text-muted py-4">
                                <i class="fas fa-inbox fa-2x mb-2 d-block"></i>
                                Aucun utilisateur trouvé
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>