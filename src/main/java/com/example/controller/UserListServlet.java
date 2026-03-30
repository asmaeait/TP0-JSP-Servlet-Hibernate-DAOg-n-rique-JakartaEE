package com.example.controller;

import com.example.dao.UserDAO;
import com.example.model.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Servlet qui affiche la liste de tous les utilisateurs
 * URL: /users
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/users")
public class UserListServlet extends HttpServlet {

    private UserDAO userDAO;

    /**
     * Initialisation de la servlet - appelée une seule fois au démarrage
     */
    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        System.out.println("=== UserListServlet initialisée ===");
    }

    /**
     * Traite les requêtes GET pour afficher la liste des utilisateurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération de tous les utilisateurs via le DAO
        List<User> users = userDAO.findAll();

        // Ajout de la liste dans l'attribut de la requête pour la JSP
        request.setAttribute("users", users);
        request.setAttribute("totalUsers", users.size());

        // Redirection vers la page JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/user-list.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("=== UserListServlet détruite ===");
    }
}