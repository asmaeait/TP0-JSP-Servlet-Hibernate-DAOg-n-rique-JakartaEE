# TP 0 : Gestion d'Inventaire avec Jakarta EE, Hibernate et DAO Générique

##  Présentation du Projet
Ce projet est une application web de gestion d'inventaire développée dans le cadre du cours **Développement JakartaEE : Spring**. Il met en œuvre une architecture **MVC** (Modèle-Vue-Contrôleur) robuste en utilisant un **DAO générique** pour centraliser la logique d'accès aux données.

### Objectifs pédagogiques
*   Maîtriser l'intégration de **JSP**, **Servlet** et **Hibernate**.
*   Utiliser le pattern **DAO générique** pour réduire la duplication de code.
*   Migrer de l'ancien namespace `javax.*` vers le nouveau standard **Jakarta EE** (`jakarta.*`).
*   Gérer plusieurs entités (`User` et `Product`) de manière uniforme.

---

## Configuration du Système

### Prérequis
*   **Java** : JDK 11 ou supérieur.
*   **Serveur** : Apache Tomcat 10.x (obligatoire pour le support Jakarta EE).
*   **Build** : Maven.
*   **Base de données** : MySQL (ou H2 pour les tests rapides).

### Dépendances principales (pom.xml)
L'application utilise les versions récentes compatibles avec Jakarta EE 9 :
*   `jakarta.jakartaee-api` (9.1.0)
*   `hibernate-core` (6.0.0.Final)
*   `mysql-connector-java` (8.0.28)

---

##  Architecture et Structure
Le projet est organisé selon une structure modulaire pour faciliter la maintenance :

| Dossier / Classe | Rôle |
| :--- | :--- |
| `com.example.model` | **Modèle** : Contient les entités JPA `User` et `Product`. |
| `com.example.dao` | **DAO** : Interface `GenericDAO` et l'implémentation `GenericDAOImpl`. |
| `com.example.controller` | **Contrôleur** : Servlets gérant les requêtes (List, Create, Update, Delete). |
| `com.example.util` | **Utility** : Gestion de la `SessionFactory` via `HibernateUtil`. |
| `src/main/webapp` | **Vue** : Pages JSP (header, footer, formulaires, listes). |

---

##  Installation et Déploiement

1.  **Cloner le projet**
2.  **Configurer la base de données** :
    *   Ouvrez `src/main/resources/hibernate.cfg.xml`.
    *   Modifiez l'URL, le login et le mot de passe de votre instance MySQL.
    *   *Note : L'option `hbm2ddl.auto` est sur `update`, les tables seront créées automatiquement.*
3.  **Compiler le projet** :
    ```bash
    mvn clean package
    ```
4.  **Lancer avec Maven** :
    ```bash
    mvn tomcat7:run
    ```
5.  **Accès** : `http://localhost:8080/inventory-management/`

---

##  Fonctionnalités Implémentées

### Gestion des Utilisateurs
*   Liste exhaustive des utilisateurs.
*   Ajout avec validation de l'email unique.
*   Mise à jour sécurisée (le mot de passe ne change que s'il est renseigné).
*   Suppression avec confirmation.

### Gestion des Produits
*   Inventaire des produits avec prix et quantité en stock.
*   Recherche dynamique par nom ou description via le `ProductDAO`.
*   Gestion des SKU (codes uniques).

---

##  Avantages du DAO Générique utilisé
*   **Réutilisation** : Les méthodes `save`, `update`, `delete`, `findById` et `findAll` sont écrites une seule fois dans `GenericDAOImpl`.
*   **Extensibilité** : Pour ajouter une nouvelle entité, il suffit de créer une classe qui hérite de `GenericDAOImpl<NouvelleEntite, Long>`.
*   **Type-Safety** : Utilisation des génériques Java pour garantir la sécurité des types à la compilation.

---

##  Dépannage (Troubleshooting)
*   **Erreur 404** : Vérifiez que Tomcat 10 est bien configuré et que le "Context Path" est correct.
*   **Erreur Hibernate** : Assurez-vous que le service MySQL est actif et que le driver est compatible.
*   **Importations** : Si vous modifiez le code, utilisez toujours `jakarta.persistence.*` et non `javax.persistence.*`.

---
