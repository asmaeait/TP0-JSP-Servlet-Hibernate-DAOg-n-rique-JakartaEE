<%@ include file="header.jsp" %>

<div class="card">
    <div class="card-header bg-danger text-white">
        <h3 class="mb-0">
            <i class="fas fa-exclamation-triangle me-2"></i>Erreur
        </h3>
    </div>
    <div class="card-body text-center py-5">
        <i class="fas fa-bug fa-4x text-muted mb-3"></i>
        <h4>Une erreur est survenue</h4>
        <p class="text-muted">Veuillez réessayer plus tard ou contacter l'administrateur.</p>
        <a href="${pageContext.request.contextPath}/" class="btn btn-primary mt-3">
            <i class="fas fa-home me-2"></i>Retour à l'accueil
        </a>
    </div>
</div>

<%@ include file="footer.jsp" %>