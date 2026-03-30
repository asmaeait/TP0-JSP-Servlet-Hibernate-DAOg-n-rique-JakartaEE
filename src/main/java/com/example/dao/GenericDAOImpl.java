package com.example.dao;

import com.example.util.HibernateUtil;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.lang.reflect.ParameterizedType;
import java.util.List;
import java.util.Optional;

/**
 * Implémentation générique de l'interface GenericDAO
 *
 * Cette classe abstraite fournit une implémentation concrète des opérations
 * CRUD de base. Les classes filles doivent étendre cette classe en précisant
 * le type de l'entité et de son identifiant.
 *
 * @param <T>  Type de l'entité
 * @param <ID> Type de l'identifiant
 *
 * @author Asma
 * @version 1.0
 */
public abstract class GenericDAOImpl<T, ID> implements GenericDAO<T, ID> {

    /**
     * La classe de l'entité (déterminée via réflexion)
     */
    protected final Class<T> entityClass;

    /**
     * Constructeur qui détermine automatiquement la classe de l'entité
     * grâce à la réflexion Java.
     */
    @SuppressWarnings("unchecked")
    public GenericDAOImpl() {
        // Récupère le type générique paramétré (T) de la classe fille
        ParameterizedType genericSuperclass = (ParameterizedType) getClass().getGenericSuperclass();
        this.entityClass = (Class<T>) genericSuperclass.getActualTypeArguments()[0];
    }

    // =====================================================
    // Opérations CRUD de base
    // =====================================================

    @Override
    public void save(T entity) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // persist() lève une exception si l'entité existe déjà
            session.persist(entity);

            transaction.commit();
            System.out.println("✓ Entité sauvegardée avec succès: " + entity);

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("✗ Erreur lors de la sauvegarde: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void update(T entity) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // merge() met à jour ou insère si l'entité n'existe pas
            session.merge(entity);

            transaction.commit();
            System.out.println("✓ Entité mise à jour avec succès: " + entity);

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("✗ Erreur lors de la mise à jour: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public Optional<T> findById(ID id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            T entity = session.get(entityClass, id);
            return Optional.ofNullable(entity);

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la recherche par ID: " + e.getMessage());
            e.printStackTrace();
            return Optional.empty();
        }
    }

    @Override
    public List<T> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Utilisation de CriteriaBuilder (plus moderne que HQL)
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<T> cq = cb.createQuery(entityClass);
            Root<T> root = cq.from(entityClass);
            cq.select(root);

            Query<T> query = session.createQuery(cq);
            return query.getResultList();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la récupération de la liste: " + e.getMessage());
            e.printStackTrace();
            return List.of(); // Retourne une liste vide
        }
    }

    @Override
    public void deleteById(ID id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            T entity = session.get(entityClass, id);
            if (entity != null) {
                session.remove(entity);
                System.out.println("✓ Entité supprimée avec succès (ID: " + id + ")");
            } else {
                System.out.println("⚠ Aucune entité trouvée avec l'ID: " + id);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("✗ Erreur lors de la suppression: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void deleteEntity(T entity) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.remove(entity);
            System.out.println("✓ Entité supprimée avec succès: " + entity);

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("✗ Erreur lors de la suppression: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public long count() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            cq.select(cb.count(cq.from(entityClass)));

            return session.createQuery(cq).getSingleResult();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors du comptage: " + e.getMessage());
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public boolean existsById(ID id) {
        return findById(id).isPresent();
    }
}