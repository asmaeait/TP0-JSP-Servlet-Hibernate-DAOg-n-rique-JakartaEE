package com.example.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * Entité représentant un utilisateur du système
 *
 * Cette classe est mappée à la table "users" dans la base de données.
 * Elle utilise les annotations JPA (Jakarta Persistence) pour le mapping ORM.
 *
 * @author Asma
 * @version 1.0
 */
@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "email", name = "uk_users_email")
        }
)
public class User implements Serializable {

    // Pour la sérialisation (bonne pratique pour les entités JPA)
    private static final long serialVersionUID = 1L;

    /**
     * Identifiant unique de l'utilisateur (clé primaire)
     * Généré automatiquement par la base de données
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    /**
     * Prénom de l'utilisateur
     */
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    /**
     * Nom de famille de l'utilisateur
     */
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    /**
     * Adresse email (unique, sert d'identifiant pour la connexion)
     */
    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;

    /**
     * Mot de passe (stocké en clair pour simplifier, mais normalement hashé)
     * Dans une application réelle, on utiliserait BCrypt ou autre algorithme de hashage
     */
    @Column(name = "password", nullable = false, length = 60)
    private String password;

    /**
     * Rôle de l'utilisateur (ADMIN, USER, etc.)
     * Permet de gérer les permissions
     */
    @Column(name = "role", nullable = false, length = 20)
    private String role;

    /**
     * Indique si l'utilisateur est actif (true) ou désactivé (false)
     */
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    /**
     * Date de création du compte
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Date createdAt;

    /**
     * Date de dernière modification
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt;

    // =====================================================
    // Constructeurs
    // =====================================================

    /**
     * Constructeur par défaut requis par Hibernate
     */
    public User() {
        this.isActive = true;
        this.role = "USER";
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    /**
     * Constructeur avec les informations essentielles
     *
     * @param firstName Prénom
     * @param lastName  Nom
     * @param email     Email
     * @param password  Mot de passe
     */
    public User(String firstName, String lastName, String email, String password) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    /**
     * Constructeur complet avec rôle
     */
    public User(String firstName, String lastName, String email, String password, String role) {
        this(firstName, lastName, email, password);
        this.role = role;
    }

    // =====================================================
    // Getters et Setters
    // =====================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    // =====================================================
    // Méthodes utilitaires
    // =====================================================

    /**
     * Retourne le nom complet de l'utilisateur
     *
     * @return "Prénom NOM"
     */
    public String getFullName() {
        return firstName + " " + lastName.toUpperCase();
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", isActive=" + isActive +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id) && Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }
}