package com.example.dao;

import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

/**
 * DAO spécifique pour l'entité User
 *
 * Étend le DAO générique pour bénéficier des opérations CRUD de base,
 * et ajoute des méthodes spécifiques aux utilisateurs.
 *
 * @author Asma
 * @version 1.0
 */
public class UserDAO extends GenericDAOImpl<User, Long> {

    /**
     * Recherche un utilisateur par son adresse email
     *
     * @param email L'email de l'utilisateur recherché
     * @return Optional contenant l'utilisateur si trouvé
     */
    public Optional<User> findByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery(
                    "FROM User WHERE email = :email",
                    User.class
            );
            query.setParameter("email", email);

            return Optional.ofNullable(query.uniqueResult());

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par email: " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * Recherche les utilisateurs par nom (prénom ou nom)
     *
     * @param keyword Le terme de recherche
     * @return Liste des utilisateurs correspondants
     */
    public List<User> searchByName(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM User WHERE LOWER(firstName) LIKE :keyword OR LOWER(lastName) LIKE :keyword";
            Query<User> query = session.createQuery(hql, User.class);
            query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par nom: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Récupère tous les utilisateurs actifs
     *
     * @return Liste des utilisateurs actifs
     */
    public List<User> findActiveUsers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery(
                    "FROM User WHERE isActive = true",
                    User.class
            );
            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la récupération des utilisateurs actifs: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Authentifie un utilisateur (vérifie email et mot de passe)
     *
     * @param email    Email de l'utilisateur
     * @param password Mot de passe (en clair pour simplification)
     * @return Optional contenant l'utilisateur si authentification réussie
     */
    public Optional<User> authenticate(String email, String password) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery(
                    "FROM User WHERE email = :email AND password = :password AND isActive = true",
                    User.class
            );
            query.setParameter("email", email);
            query.setParameter("password", password);

            return Optional.ofNullable(query.uniqueResult());

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de l'authentification: " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }
}