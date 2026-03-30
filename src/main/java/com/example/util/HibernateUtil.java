package com.example.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Classe utilitaire pour la gestion de la SessionFactory Hibernate
 *
 * Cette classe suit le pattern Singleton pour garantir qu'une seule
 * instance de SessionFactory est créée pour toute l'application.
 *
 * @author : Asma
 * @version 1.0
 */
public class HibernateUtil {

    /**
     * SessionFactory est thread-safe et doit être partagée par toute l'application.
     * Elle est responsable de la création des sessions Hibernate.
     */
    private static SessionFactory sessionFactory;

    /**
     * Bloc static d'initialisation - exécuté une seule fois au chargement de la classe
     */
    static {
        try {
            // Chargement de la configuration depuis hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure(); // Par défaut cherche "hibernate.cfg.xml" dans le classpath

            // Création du service registry (gère les services Hibernate)
            ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties())
                    .build();

            // Création de la SessionFactory
            sessionFactory = configuration.buildSessionFactory(serviceRegistry);

            System.out.println("=== Hibernate initialisé avec succès ===");
            System.out.println("SessionFactory créée: " + sessionFactory);

        } catch (Throwable ex) {
            // En cas d'erreur, on affiche l'exception et on arrête l'application
            System.err.println("ERREUR FATALE: Échec de l'initialisation de Hibernate");
            System.err.println("Détail: " + ex.getMessage());
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }

    /**
     * Retourne l'unique instance de SessionFactory
     *
     * @return SessionFactory - La fabrique de sessions Hibernate
     */
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    /**
     * Ferme proprement la SessionFactory libérant toutes les ressources
     * Cette méthode doit être appelée à l'arrêt de l'application
     */
    public static void shutdown() {
        if (sessionFactory != null) {
            System.out.println("=== Fermeture de Hibernate ===");
            sessionFactory.close();
            sessionFactory = null;
        }
    }

    /**
     * Vérifie si la SessionFactory est correctement initialisée
     *
     * @return true si la SessionFactory est prête à être utilisée
     */
    public static boolean isInitialized() {
        return sessionFactory != null && !sessionFactory.isClosed();
    }
}