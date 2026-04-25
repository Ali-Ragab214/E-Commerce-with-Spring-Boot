package com.dailycodework.dream_shops.service.category;

import com.dailycodework.dream_shops.dto.CategoryDto;
import com.dailycodework.dream_shops.dto.CategoryRequest;
import com.dailycodework.dream_shops.exceptions.AlreadyExists;
import com.dailycodework.dream_shops.exceptions.ResourceNotFoundException;
import com.dailycodework.dream_shops.mapper.CategoryMapper;
import com.dailycodework.dream_shops.model.Category;
import com.dailycodework.dream_shops.repository.ICategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoryService implements  ICategoryService {
    private final ICategoryRepository categoryRepository;
    @Override
    public CategoryDto getCategoryById(Long id) {
        Category c = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category not found"));
        return CategoryMapper.toDto(c);
    }

    @Override
    public CategoryDto getCategoryByName(String name) {
        Category c = categoryRepository.findByName(name)
                .orElseThrow(()-> new ResourceNotFoundException("Category not found"));
        return CategoryMapper.toDto(c);

    }

    @Override
    public List<CategoryDto> getAllCategories() {
       List<Category> categories = categoryRepository.findAll();
       return categories.stream()
               .map(CategoryMapper::toDto)
               .toList();
    }

    @Override
    public CategoryDto createCategory(CategoryRequest request) {
        if(categoryRepository.findByName(request.getName()).isPresent()){
            throw new AlreadyExists("Category with name already exists");
        }
        Category category = CategoryMapper.toEntity(request);
        category = categoryRepository.save(category);
        return CategoryMapper.toDto(category);
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryRequest request) {
         Category c = categoryRepository.findById(id)
                 .orElseThrow(()-> new ResourceNotFoundException("Category not found"));

        if(categoryRepository.findByName(request.getName()).isPresent()){
            throw new AlreadyExists("Category with name already exists");
        }
         c.setName(request.getName());
         c = categoryRepository.save(c);
         return CategoryMapper.toDto(c);
    }

    @Override
    public void deleteCategory(Long id) {
    Category category = categoryRepository.findById(id)
            .orElseThrow(()-> new ResourceNotFoundException("Category not found"));
    categoryRepository.delete(category);
    }
}
