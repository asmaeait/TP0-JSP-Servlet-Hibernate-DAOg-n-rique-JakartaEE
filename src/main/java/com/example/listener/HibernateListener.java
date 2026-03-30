package com.example.listener;

import com.example.util.HibernateUtil;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Listener qui initialise et ferme Hibernate au démarrage/arrêt de l'application
 *
 * Ce listener s'exécute automatiquement lorsque l'application web est déployée
 * sur le serveur Tomcat. Il garantit que Hibernate est prêt avant que les
 * premières requêtes n'arrivent.
 *
 * @author Asma
 * @version 1.0
 */
@WebListener
public class HibernateListener implements ServletContextListener {

    /**
     * Méthode appelée au démarrage de l'application
     * Initialise la SessionFactory Hibernate
     *
     * @param sce Le contexte de l'application
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("==========================================");
        System.out.println("=== Application de Gestion d'Inventaire ===");
        System.out.println("=== Développée par Asma                 ===");
        System.out.println("==========================================");
        System.out.println("Démarrage de l'application...");
        System.out.println("Initialisation de Hibernate...");

        try {
            // Initialisation de Hibernate
            HibernateUtil.getSessionFactory();

            if (HibernateUtil.isInitialized()) {
                System.out.println("✓ Hibernate initialisé avec succès !");
                System.out.println("✓ Base de données connectée !");
            } else {
                System.err.println("✗ Échec de l'initialisation de Hibernate !");
            }

        } catch (Exception e) {
            System.err.println("✗ Erreur critique lors de l'initialisation de Hibernate !");
            e.printStackTrace();
        }

        System.out.println("==========================================");
        System.out.println("=== Application prête à être utilisée ===");
        System.out.println("==========================================");
    }

    /**
     * Méthode appelée à l'arrêt de l'application
     * Ferme proprement la SessionFactory Hibernate
     *
     * @param sce Le contexte de l'application
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("==========================================");
        System.out.println("Arrêt de l'application...");
        System.out.println("Fermeture de Hibernate...");

        try {
            HibernateUtil.shutdown();
            System.out.println("✓ Hibernate fermé avec succès !");
        } catch (Exception e) {
            System.err.println("✗ Erreur lors de la fermeture de Hibernate !");
            e.printStackTrace();
        }

        System.out.println("=== Application arrêtée ===");
        System.out.println("==========================================");
    }
}