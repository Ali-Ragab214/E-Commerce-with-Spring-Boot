package com.dailycodework.dream_shops.mapper;

import com.dailycodework.dream_shops.dto.CategoryDto;
import com.dailycodework.dream_shops.dto.CategoryRequest;
import com.dailycodework.dream_shops.model.Category;

public class CategoryMapper {

    public static CategoryDto toDto (Category category){

       return  CategoryDto.builder()
               .id(category.getId())
               .name(category.getName())
               .build();
    }

    public  static Category toEntity (CategoryRequest request ) {
        Category category = new Category();
        category.setName(request.getName());
        return category;
    }


}
