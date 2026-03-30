package com.example.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

/**
 * Entité représentant un produit dans l'inventaire
 *
 * Cette classe est mappée à la table "products" dans la base de données.
 *
 * @author Asma
 * @version 1.0
 */
@Entity
@Table(
        name = "products",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "sku", name = "uk_products_sku")
        },
        indexes = {
                @Index(name = "idx_products_name", columnList = "name"),
                @Index(name = "idx_products_price", columnList = "price")
        }
)
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Identifiant unique du produit (clé primaire)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    /**
     * Nom du produit
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Description détaillée du produit
     */
    @Column(name = "description", length = 500)
    private String description;

    /**
     * Prix unitaire du produit (avec 2 décimales)
     */
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /**
     * Quantité disponible en stock
     */
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    /**
     * Code SKU (Stock Keeping Unit) - identifiant unique du produit
     */
    @Column(name = "sku", nullable = false, unique = true, length = 50)
    private String sku;

    /**
     * Catégorie du produit (pour future évolution)
     */
    @Column(name = "category", length = 50)
    private String category;

    /**
     * Indique si le produit est disponible à la vente
     */
    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable;

    /**
     * Date de création du produit
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Date createdAt;

    /**
     * Date de dernière modification
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt;

    // =====================================================
    // Constructeurs
    // =====================================================

    /**
     * Constructeur par défaut requis par Hibernate
     */
    public Product() {
        this.isAvailable = true;
        this.stockQuantity = 0;
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    /**
     * Constructeur avec les informations essentielles
     */
    public Product(String name, String description, BigDecimal price,
                   Integer stockQuantity, String sku) {
        this();
        this.name = name;
        this.description = description;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.sku = sku;
    }

    /**
     * Constructeur complet
     */
    public Product(String name, String description, BigDecimal price,
                   Integer stockQuantity, String sku, String category) {
        this(name, description, price, stockQuantity, sku);
        this.category = category;
    }

    // =====================================================
    // Getters et Setters
    // =====================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    // =====================================================
    // Méthodes utilitaires
    // =====================================================

    /**
     * Vérifie si le produit est en stock (quantité > 0)
     */
    public boolean isInStock() {
        return stockQuantity != null && stockQuantity > 0;
    }

    /**
     * Diminue le stock d'une quantité donnée
     *
     * @param quantity Quantité à retirer
     * @return true si l'opération a réussi, false si stock insuffisant
     */
    public boolean decreaseStock(int quantity) {
        if (stockQuantity >= quantity) {
            this.stockQuantity -= quantity;
            this.updatedAt = new Date();
            return true;
        }
        return false;
    }

    /**
     * Augmente le stock d'une quantité donnée
     */
    public void increaseStock(int quantity) {
        this.stockQuantity += quantity;
        this.updatedAt = new Date();
    }

    /**
     * Calcule la valeur totale du stock pour ce produit
     */
    public BigDecimal getTotalStockValue() {
        if (price == null || stockQuantity == null) {
            return BigDecimal.ZERO;
        }
        return price.multiply(BigDecimal.valueOf(stockQuantity));
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", sku='" + sku + '\'' +
                ", stockQuantity=" + stockQuantity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id) && Objects.equals(sku, product.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sku);
    }
}