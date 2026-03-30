package com.example.controller;

import com.example.dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet qui traite la suppression d'un produit
 * URL: /delete-product
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/delete-product")
public class ProductDeleteServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.isEmpty()) {
            try {
                Long id = Long.parseLong(idParam);
                productDAO.deleteById(id);
                response.sendRedirect(request.getContextPath() + "/products?success=deleted");
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/products?error=missing_id");
        }
    }
}