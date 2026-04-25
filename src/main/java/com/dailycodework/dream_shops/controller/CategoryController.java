package com.dailycodework.dream_shops.controller;

import com.dailycodework.dream_shops.dto.CategoryRequest;
import com.dailycodework.dream_shops.repository.ICategoryRepository;
import com.dailycodework.dream_shops.response.ApiResponse;
import com.dailycodework.dream_shops.service.category.CategoryService;
import com.dailycodework.dream_shops.service.category.ICategoryService;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/categories")
public class CategoryController {

    private final ICategoryService categoryService;

    @GetMapping
    public ResponseEntity<ApiResponse>  getAllCategories()
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Categories fetched successfully",
                        categoryService.getAllCategories(),
                        true,
                        200
                )
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getCategoryById(@PathVariable Long id )
    {
        return  ResponseEntity.ok(
                new ApiResponse(
                        "Category fetched successfully",
                        categoryService.getCategoryById(id),
                        true,
                        200
                )
        );
    }

        @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse> getCategoryByName(@PathVariable String name )
        {
            return  ResponseEntity.ok(
                    new ApiResponse(
                            "Category fetched successfully",
                            categoryService.getCategoryByName(name),
                            true,
                            HttpStatus.OK.value()                    )
            );
        }


        @PostMapping
    public ResponseEntity<ApiResponse> createCategory(@Valid @RequestBody CategoryRequest request)
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ApiResponse(
                            "Category created successfully",
                            categoryService.createCategory(request),
                            true,
                            201
                    )
            );
        }

        @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateCategory(@PathVariable Long id,@Valid @RequestBody CategoryRequest request)
        {
            return  ResponseEntity.ok(
                    new ApiResponse(
                            "Category updated successfully",
                            categoryService.updateCategory(id, request),
                            true,
                            200
                    )
            );
        }


        @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse> deleteCategory(@PathVariable Long id)
        {
            categoryService.deleteCategory(id);
            return  ResponseEntity.ok(
                    new ApiResponse(
                            "Category deleted successfully",
                            null,
                            true,
                            200
                    )
            );
         }

}
