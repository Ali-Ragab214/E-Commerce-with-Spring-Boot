package com.dailycodework.dream_shops.repository;

import com.dailycodework.dream_shops.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICartRepository extends JpaRepository<Cart, Long> {
    //GetCartByCustomerId   SaveCart
}
