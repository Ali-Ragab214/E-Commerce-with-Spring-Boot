package com.dailycodework.dream_shops.repository;

import com.dailycodework.dream_shops.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICartItemRepository extends JpaRepository<CartItem, Long> {
    void deleteAllByCartId(Long id);
}
