package com.example.controller;

import com.example.dao.UserDAO;
import com.example.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * Servlet qui traite la mise à jour d'un utilisateur existant
 * URL: /update-user
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/update-user")
public class UserUpdateServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Récupération des paramètres
        String idParam = request.getParameter("id");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validation de l'ID
        if (idParam == null || idParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/users?error=missing_id");
            return;
        }

        try {
            Long id = Long.parseLong(idParam);
            Optional<User> userOpt = userDAO.findById(id);

            if (userOpt.isPresent()) {
                User user = userOpt.get();

                // Mise à jour des champs
                if (firstName != null && !firstName.trim().isEmpty()) {
                    user.setFirstName(firstName.trim());
                }
                if (lastName != null && !lastName.trim().isEmpty()) {
                    user.setLastName(lastName.trim());
                }
                if (email != null && !email.trim().isEmpty()) {
                    // Vérifier que le nouvel email n'est pas déjà utilisé par un autre utilisateur
                    Optional<User> existingUser = userDAO.findByEmail(email.trim());
                    if (existingUser.isPresent() && !existingUser.get().getId().equals(id)) {
                        request.setAttribute("errorMessage", "Cet email est déjà utilisé par un autre utilisateur !");
                        request.getRequestDispatcher("/WEB-INF/views/user-form.jsp").forward(request, response);
                        return;
                    }
                    user.setEmail(email.trim());
                }

                // Mise à jour du mot de passe uniquement s'il est fourni
                if (password != null && !password.trim().isEmpty()) {
                    user.setPassword(password.trim());
                }

                // Sauvegarde des modifications
                userDAO.update(user);
                response.sendRedirect(request.getContextPath() + "/users?success=updated");

            } else {
                response.sendRedirect(request.getContextPath() + "/users?error=user_not_found");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/users?error=invalid_id");
        }
    }
}