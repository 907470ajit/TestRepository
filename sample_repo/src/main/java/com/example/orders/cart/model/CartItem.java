package com.example.orders.cart.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** JPA entity for a user's cart. Persisted in the PostgreSQL orders database (AC10, AC12). */
@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    private String id;
    private String userId;
    private String productId;
    private int quantity;

    protected CartItem() {}

    public CartItem(String id, String userId, String productId, int quantity) {
        this.id = id;
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getProductId() { return productId; }
    public int getQuantity() { return quantity; }
}
