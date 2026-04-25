package com.dailycodework.dream_shops.dto;

import com.dailycodework.dream_shops.model.CartItem;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@Data
@Builder
public class CartDto {
    private  Long cartId;
    private BigDecimal totalAmount;
    private Set<CartItem> items;
}
