package com.example.controller;

import com.example.dao.ProductDAO;
import com.example.model.Product;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * Servlet qui affiche le formulaire d'ajout/modification de produit
 * URL: /product-form
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/product-form")
public class ProductFormServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String productId = request.getParameter("id");

        if ("edit".equals(action) && productId != null && !productId.isEmpty()) {
            try {
                Long id = Long.parseLong(productId);
                Optional<Product> productOpt = productDAO.findById(id);

                if (productOpt.isPresent()) {
                    request.setAttribute("product", productOpt.get());
                    request.setAttribute("isEditMode", true);
                } else {
                    request.setAttribute("errorMessage", "Produit non trouvé !");
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "ID produit invalide !");
            }
        } else {
            request.setAttribute("isEditMode", false);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/product-form.jsp");
        dispatcher.forward(request, response);
    }
}