package com.dailycodework.dream_shops.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String name;

    @NotBlank(message = "Brand is required")
    private String brand;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    @Min(value = 0, message = "Inventory can't be negative")
    private int inventory;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Category id is required")
    private Long categoryId;
}