package com.dailycodework.dream_shops.controller;

import com.dailycodework.dream_shops.dto.ProductRequest;
import com.dailycodework.dream_shops.response.ApiResponse;
import com.dailycodework.dream_shops.service.product.IProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/products")
public class ProductController {
    private final IProductService productService ;
    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllProducts()
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully",
                        productService.getAllProducts(),
                        true,
                        200
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getProductById(@PathVariable Long id)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product fetched successfully",
                        productService.getProductById(id),
                        true,
                        200
                )
        );
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<ApiResponse> getProductsByCategory(@PathVariable String categoryName)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully",
                        productService.getProductsByCategory(categoryName),
                        true,
                        200
                )
        );
    }

        @GetMapping("/brand/{brand}")
    public ResponseEntity<ApiResponse> getProductsByBrand(@PathVariable String brand)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully",
                        productService.getProductsByBrand(brand),
                        true,
                        200
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse> createProduct(@Valid @RequestBody ProductRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse(
                        "Product created successfully",
                        productService.createProduct(request),
                        true,
                        201
                )
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateProduct(@Valid @RequestBody ProductRequest request,@PathVariable Long id)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Product updated successfully",
                        productService.updateProduct(id,request),
                        true,
                        200
                )
        );
    }


        @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long id) {
            productService.deleteProduct(id);
            return ResponseEntity.ok(
                    new ApiResponse(
                            "Product deleted successfully",
                            null,
                            true,
                            200
                    )
            );
        }

    @GetMapping("/category/{categoryName}/brand/{brand}")
public  ResponseEntity<ApiResponse> getProductByCategoryAndBrand(@PathVariable String categoryName,@PathVariable String brand)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully",
                        productService.getProductByCategoryAndBrand(categoryName,brand),
                        true,
                        200
                )
        );
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<ApiResponse> getProductByName(@PathVariable String name)
    {
        return ResponseEntity.ok(
                new ApiResponse(
                        "Products fetched successfully",
                        productService.getProductByName(name),
                        true,
                        200
                )
        );
     }


     @GetMapping("/count")
    public ResponseEntity<ApiResponse> countProductsByBrandAndName(@RequestParam String brand,@RequestParam String name)
     {
         Long count = productService.countProductsByBrandAndName(brand, name);
         return ResponseEntity.ok(
                 new ApiResponse(
                         "Product count fetched successfully",
                         count,
                         true,
                         200
                 )
         );
     }

     @GetMapping("/filter")
     public ResponseEntity<ApiResponse> getProductsByBrandAndName(@RequestParam String brand,@RequestParam String name)
     {
         //why RequestParam and not PathVariable because we want to filter products by brand and name using query parameters in the URL, for example: /products?brand=BrandName&name=ProductName
         return ResponseEntity.ok(
                 new ApiResponse(
                         "Products fetched successfully",
                         productService.getProductsByBrand(brand)
                                 .stream()
                                 .filter(product -> product.getName().equalsIgnoreCase(name))
                                 .toList(),
                         true,
                         200
                 )
         );
     }

}
