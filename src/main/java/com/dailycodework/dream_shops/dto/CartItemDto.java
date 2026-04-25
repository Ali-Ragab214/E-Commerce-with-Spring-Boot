package com.dailycodework.dream_shops.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CartItemDto {

    private Long productId;
    String productName;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;

}
