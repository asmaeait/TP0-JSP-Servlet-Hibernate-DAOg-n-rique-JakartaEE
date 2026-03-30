package com.example.dao;

import com.example.model.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * DAO spécifique pour l'entité Product
 *
 * Étend le DAO générique et ajoute des méthodes spécifiques
 * à la gestion des produits.
 *
 * @author Asma
 * @version 1.0
 */
public class ProductDAO extends GenericDAOImpl<Product, Long> {

    /**
     * Recherche un produit par son SKU (Stock Keeping Unit)
     *
     * @param sku Le SKU du produit recherché
     * @return Optional contenant le produit si trouvé
     */
    public Optional<Product> findBySku(String sku) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product WHERE sku = :sku",
                    Product.class
            );
            query.setParameter("sku", sku);

            return Optional.ofNullable(query.uniqueResult());

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par SKU: " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * Recherche les produits par nom ou description
     *
     * @param keyword Le terme de recherche
     * @return Liste des produits correspondants
     */
    public List<Product> searchByKeyword(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Product WHERE LOWER(name) LIKE :keyword OR LOWER(description) LIKE :keyword";
            Query<Product> query = session.createQuery(hql, Product.class);
            query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par mot-clé: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Récupère les produits dont le stock est inférieur à un seuil
     * (utile pour les alertes de réapprovisionnement)
     *
     * @param threshold Le seuil minimum
     * @return Liste des produits en stock faible
     */
    public List<Product> findLowStockProducts(int threshold) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product WHERE stockQuantity <= :threshold AND isAvailable = true",
                    Product.class
            );
            query.setParameter("threshold", threshold);

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la récupération des produits en stock faible: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Récupère les produits par catégorie
     *
     * @param category La catégorie des produits recherchés
     * @return Liste des produits de la catégorie
     */
    public List<Product> findByCategory(String category) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product WHERE category = :category",
                    Product.class
            );
            query.setParameter("category", category);

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par catégorie: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Récupère les produits dont le prix est compris entre min et max
     *
     * @param minPrice Prix minimum
     * @param maxPrice Prix maximum
     * @return Liste des produits dans la fourchette de prix
     */
    public List<Product> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> query = session.createQuery(
                    "FROM Product WHERE price BETWEEN :minPrice AND :maxPrice",
                    Product.class
            );
            query.setParameter("minPrice", minPrice);
            query.setParameter("maxPrice", maxPrice);

            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par prix: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * Calcule la valeur totale de l'inventaire (somme des prix * stock)
     *
     * @return La valeur totale de l'inventaire
     */
    public BigDecimal getTotalInventoryValue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<BigDecimal> query = session.createQuery(
                    "SELECT SUM(price * stockQuantity) FROM Product WHERE isAvailable = true",
                    BigDecimal.class
            );
            BigDecimal result = query.uniqueResult();
            return result != null ? result : BigDecimal.ZERO;

        } catch (Exception e) {
            System.err.println("✗ Erreur lors du calcul de la valeur d'inventaire: " + e.getMessage());
            e.printStackTrace();
            return BigDecimal.ZERO;
        }
    }
}