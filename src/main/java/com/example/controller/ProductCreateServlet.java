package com.example.controller;

import com.example.dao.ProductDAO;
import com.example.model.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * Servlet qui traite la création d'un nouveau produit
 * URL: /create-product
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/create-product")
public class ProductCreateServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Récupération des paramètres
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String stockQuantityStr = request.getParameter("stockQuantity");
            String sku = request.getParameter("sku");
            String category = request.getParameter("category");

            // Validation des données
            if (name == null || name.trim().isEmpty() ||
                    priceStr == null || priceStr.isEmpty() ||
                    stockQuantityStr == null || stockQuantityStr.isEmpty() ||
                    sku == null || sku.trim().isEmpty()) {

                request.setAttribute("errorMessage", "Les champs obligatoires sont manquants !");
                request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
                return;
            }

            // Vérification que le SKU n'existe pas déjà
            if (productDAO.findBySku(sku.trim()).isPresent()) {
                request.setAttribute("errorMessage", "Un produit avec ce SKU existe déjà !");
                request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
                return;
            }

            // Conversion des types
            BigDecimal price = new BigDecimal(priceStr);
            Integer stockQuantity = Integer.parseInt(stockQuantityStr);

            // Validation des valeurs
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                request.setAttribute("errorMessage", "Le prix doit être supérieur à 0 !");
                request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
                return;
            }

            if (stockQuantity < 0) {
                request.setAttribute("errorMessage", "La quantité en stock ne peut pas être négative !");
                request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
                return;
            }

            // Création du produit
            Product product = new Product(
                    name.trim(),
                    description != null ? description.trim() : "",
                    price,
                    stockQuantity,
                    sku.trim().toUpperCase(),
                    category != null ? category.trim() : "Non catégorisé"
            );

            // Sauvegarde
            productDAO.save(product);
            response.sendRedirect(request.getContextPath() + "/products?success=created");

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Format de nombre invalide !");
            request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Erreur lors de la création du produit: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
        }
    }
}