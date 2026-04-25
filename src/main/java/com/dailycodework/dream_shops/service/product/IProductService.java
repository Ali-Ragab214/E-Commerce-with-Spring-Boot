package com.dailycodework.dream_shops.service.product;

import com.dailycodework.dream_shops.dto.ProductDto;
import com.dailycodework.dream_shops.dto.ProductRequest;
import com.dailycodework.dream_shops.model.Product;

import java.util.List;

public interface IProductService {

    ProductDto createProduct(ProductRequest request);
        ProductDto getProductById(Long id);
        List<ProductDto> getAllProducts();
        List<ProductDto> getProductsByCategory(String categoryName);
        List<ProductDto> getProductsByBrand(String brand);
        List<ProductDto> getProductByCategoryAndBrand(String categoryName, String brand);
        List<ProductDto> getProductByName(String name);
        ProductDto updateProduct(Long id, ProductRequest request);
        Long countProductsByBrandAndName(String brand, String name);
        void deleteProduct(Long id);


}
