package com.dailycodework.dream_shops.model;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem extends BaseEntity{

    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
    //we use BigDecimal for price to avoid precision issues that can arise with floating-point types like double or float. BigDecimal provides better control over decimal numbers, making it ideal for financial calculations where accuracy is crucial.


    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "product_id")//foreign key column بنحط ال وان في الميني
    private Product product;
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "cart_id")//foreign key column بنحط ال وان في الميني
    private Cart cart;

    public void setTotalPrice()
    {
        this.totalPrice=this.unitPrice.multiply(new BigDecimal(quantity));
    }

}
