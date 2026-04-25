package com.dailycodework.dream_shops.service.cart;

import com.dailycodework.dream_shops.dto.CartDto;
import com.dailycodework.dream_shops.model.Cart;

import java.math.BigDecimal;

public interface ICartService {

Cart getCart(Long Id);
void clearCart(Long Id);
BigDecimal getTotalPrice(Long Id);
}
