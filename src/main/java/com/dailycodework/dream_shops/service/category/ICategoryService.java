package com.dailycodework.dream_shops.service.category;

import com.dailycodework.dream_shops.dto.CategoryDto;
import com.dailycodework.dream_shops.dto.CategoryRequest;
import com.dailycodework.dream_shops.model.Category;

import java.util.List;

public interface ICategoryService {
       CategoryDto getCategoryById(Long id);
       CategoryDto getCategoryByName(String name);
        List<CategoryDto>  getAllCategories();
        CategoryDto createCategory(CategoryRequest request);
        CategoryDto updateCategory(Long id, CategoryRequest request);
        void deleteCategory(Long id);

}
