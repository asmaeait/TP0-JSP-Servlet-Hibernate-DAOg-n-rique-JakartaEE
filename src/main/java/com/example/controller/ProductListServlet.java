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
import java.util.List;

/**
 * Servlet qui affiche la liste des produits avec recherche
 * URL: /products
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/products")
public class ProductListServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");
        String category = request.getParameter("category");
        String lowStock = request.getParameter("lowStock");

        List<Product> products;

        // Recherche par mot-clé
        if (keyword != null && !keyword.trim().isEmpty()) {
            products = productDAO.searchByKeyword(keyword.trim());
            request.setAttribute("keyword", keyword);

            // Filtre par catégorie
        } else if (category != null && !category.trim().isEmpty()) {
            products = productDAO.findByCategory(category.trim());
            request.setAttribute("selectedCategory", category);

            // Filtre stock faible
        } else if ("true".equals(lowStock)) {
            products = productDAO.findLowStockProducts(10);
            request.setAttribute("showLowStock", true);

            // Tous les produits
        } else {
            products = productDAO.findAll();
        }

        // Ajout des données pour la vue
        request.setAttribute("products", products);
        request.setAttribute("totalProducts", products.size());
        request.setAttribute("totalInventoryValue", productDAO.getTotalInventoryValue());

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/product-list.jsp");
        dispatcher.forward(request, response);
    }
}