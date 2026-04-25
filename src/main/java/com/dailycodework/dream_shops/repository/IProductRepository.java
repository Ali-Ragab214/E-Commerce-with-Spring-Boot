package com.dailycodework.dream_shops.repository;

import com.dailycodework.dream_shops.dto.ProductDto;
import com.dailycodework.dream_shops.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface IProductRepository  extends JpaRepository<Product, Long> {
    List<Product> findByCategoryName(String categoryName);
    List<Product> findByCategoryNameAndBrand(String category,String brand);
    List<Product> findByName(String name);

}
