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
import java.util.Optional;

/**
 * Servlet qui traite la mise à jour d'un produit existant
 * URL: /update-product
 *
 * @author Asma
 * @version 1.0
 */
@WebServlet("/update-product")
public class ProductUpdateServlet extends HttpServlet {

    private ProductDAO productDAO;

    @Override
    public void init() throws ServletException {
        productDAO = new ProductDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String idParam = request.getParameter("id");
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String stockQuantityStr = request.getParameter("stockQuantity");
            String sku = request.getParameter("sku");
            String category = request.getParameter("category");

            if (idParam == null || idParam.isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/products?error=missing_id");
                return;
            }

            Long id = Long.parseLong(idParam);
            Optional<Product> productOpt = productDAO.findById(id);

            if (productOpt.isPresent()) {
                Product product = productOpt.get();

                // Mise à jour des champs
                if (name != null && !name.trim().isEmpty()) {
                    product.setName(name.trim());
                }
                if (description != null) {
                    product.setDescription(description.trim());
                }
                if (category != null) {
                    product.setCategory(category.trim());
                }
                if (priceStr != null && !priceStr.isEmpty()) {
                    BigDecimal price = new BigDecimal(priceStr);
                    if (price.compareTo(BigDecimal.ZERO) > 0) {
                        product.setPrice(price);
                    }
                }
                if (stockQuantityStr != null && !stockQuantityStr.isEmpty()) {
                    Integer stock = Integer.parseInt(stockQuantityStr);
                    if (stock >= 0) {
                        product.setStockQuantity(stock);
                    }
                }

                // Vérification du SKU si modifié
                if (sku != null && !sku.trim().isEmpty()) {
                    String newSku = sku.trim().toUpperCase();
                    Optional<Product> existingProduct = productDAO.findBySku(newSku);
                    if (existingProduct.isPresent() && !existingProduct.get().getId().equals(id)) {
                        request.setAttribute("errorMessage", "Ce SKU est déjà utilisé par un autre produit !");
                        request.getRequestDispatcher("/WEB-INF/views/product-form.jsp").forward(request, response);
                        return;
                    }
                    product.setSku(newSku);
                }

                productDAO.update(product);
                response.sendRedirect(request.getContextPath() + "/products?success=updated");

            } else {
                response.sendRedirect(request.getContextPath() + "/products?error=product_not_found");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/products?error=invalid_data");
        }
    }
}