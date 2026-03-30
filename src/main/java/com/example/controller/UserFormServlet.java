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
import java.util.Optional;

/**
 * Servlet qui affiche le formulaire d'ajout/modification d'utilisateur
 * URL: /user-form
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/user-form")
public class UserFormServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Vérifie si on est en mode édition (action=edit)
        String action = request.getParameter("action");
        String userId = request.getParameter("id");

        if ("edit".equals(action) && userId != null && !userId.isEmpty()) {
            try {
                Long id = Long.parseLong(userId);
                Optional<User> userOpt = userDAO.findById(id);

                if (userOpt.isPresent()) {
                    request.setAttribute("user", userOpt.get());
                    request.setAttribute("isEditMode", true);
                } else {
                    request.setAttribute("errorMessage", "Utilisateur non trouvé !");
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "ID utilisateur invalide !");
            }
        } else {
            request.setAttribute("isEditMode", false);
        }

        // Redirection vers le formulaire JSP
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/user-form.jsp");
        dispatcher.forward(request, response);
    }
}