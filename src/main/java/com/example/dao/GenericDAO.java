package com.example.dao;

import java.util.List;
import java.util.Optional;

/**
 * Interface générique pour les opérations CRUD (Create, Read, Update, Delete)
 *
 * Cette interface définit les opérations de base qui seront communes à toutes
 * les entités. L'utilisation des génériques permet d'éviter la duplication de code.
 *
 * @param <T>  Type de l'entité (ex: User, Product)
 * @param <ID> Type de l'identifiant (ex: Long, Integer)
 *
 * @author Asma
 * @version 1.0
 */
public interface GenericDAO<T, ID> {

    /**
     * Persiste une nouvelle entité dans la base de données
     *
     * @param entity L'entité à sauvegarder
     */
    void save(T entity);

    /**
     * Met à jour une entité existante dans la base de données
     *
     * @param entity L'entité à mettre à jour
     */
    void update(T entity);

    /**
     * Recherche une entité par son identifiant
     *
     * @param id L'identifiant de l'entité recherchée
     * @return Un Optional contenant l'entité si trouvée, vide sinon
     */
    Optional<T> findById(ID id);

    /**
     * Récupère toutes les entités de ce type
     *
     * @return Liste de toutes les entités (peut être vide)
     */
    List<T> findAll();

    /**
     * Supprime une entité par son identifiant
     *
     * @param id L'identifiant de l'entité à supprimer
     */
    void deleteById(ID id);

    /**
     * Supprime une entité
     *
     * @param entity L'entité à supprimer
     */
    void deleteEntity(T entity);

    /**
     * Compte le nombre total d'entités
     *
     * @return Le nombre d'entités
     */
    long count();

    /**
     * Vérifie si une entité existe par son identifiant
     *
     * @param id L'identifiant à vérifier
     * @return true si l'entité existe, false sinon
     */
    boolean existsById(ID id);
}