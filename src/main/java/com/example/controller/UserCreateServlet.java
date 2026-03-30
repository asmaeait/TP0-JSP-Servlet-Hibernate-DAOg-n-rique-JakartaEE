package com.example.controller;

import com.example.dao.UserDAO;
import com.example.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet qui traite la création d'un nouvel utilisateur
 * URL: /create-user
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/create-user")
public class UserCreateServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération des paramètres du formulaire
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validation simple des données
        if (firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            request.setAttribute("errorMessage", "Tous les champs sont obligatoires !");
            request.getRequestDispatcher("/WEB-INF/views/user-form.jsp").forward(request, response);
            return;
        }

        // Vérification que l'email n'existe pas déjà
        if (userDAO.findByEmail(email).isPresent()) {
            request.setAttribute("errorMessage", "Un utilisateur avec cet email existe déjà !");
            request.getRequestDispatcher("/WEB-INF/views/user-form.jsp").forward(request, response);
            return;
        }

        // Création du nouvel utilisateur
        User newUser = new User(firstName.trim(), lastName.trim(), email.trim(), password.trim());

        // Sauvegarde en base de données
        userDAO.save(newUser);

        // Redirection vers la liste des utilisateurs
        response.sendRedirect(request.getContextPath() + "/users");
    }
}