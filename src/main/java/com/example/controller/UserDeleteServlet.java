package com.example.controller;

import com.example.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet qui traite la suppression d'un utilisateur
 * URL: /delete-user
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/delete-user")
public class UserDeleteServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                userDAO.deleteById(id);
                response.sendRedirect(request.getContextPath() + "/users?success=deleted");
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/users?error=invalid_id");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/users?error=missing_id");
        }
    }
}