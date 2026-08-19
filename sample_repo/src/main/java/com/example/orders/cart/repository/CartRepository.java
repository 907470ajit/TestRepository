package com.example.orders.cart.repository;

import com.example.orders.cart.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

/** Persistence layer for cart items (CartRepository — AC10). */
@Repository
public interface CartRepository extends JpaRepository<CartItem, String> {
    List<CartItem> findByUserId(String userId);
    Optional<CartItem> findById(String cartId);
}
