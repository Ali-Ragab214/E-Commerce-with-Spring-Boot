package com.dailycodework.dream_shops.mapper;

import com.dailycodework.dream_shops.dto.ProductDto;
import com.dailycodework.dream_shops.dto.ProductRequest;
import com.dailycodework.dream_shops.model.Category;
import com.dailycodework.dream_shops.model.Image;
import com.dailycodework.dream_shops.model.Product;

import java.util.List;
import java.util.stream.Collectors;

public class ProductMapper {

    public static ProductDto toDto(Product product) {
        List<String> imageUrls = null;

        if (product.getImages() != null) {
            imageUrls = product.getImages()
                    .stream()
                    .map(Image::getDownloadUrl)
                    .toList();
        }

        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .brand(product.getBrand())
                .price(product.getPrice())
                .inventory(product.getInventory())
                .description(product.getDescription())
                .categoryName(product.getCategory().getName())
                .imageUrls(imageUrls)
                .build();
    }


    public static Product toEntity(ProductRequest request, Category category) {
        Product product = new Product();

        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setInventory(request.getInventory());
        product.setDescription(request.getDescription());
        product.setCategory(category);

        return product;
    }
    public static void updateEntity(Product product, ProductRequest request, Category category) {
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setPrice(request.getPrice());
        product.setInventory(request.getInventory());
        product.setDescription(request.getDescription());
        product.setCategory(category);
    }
}
