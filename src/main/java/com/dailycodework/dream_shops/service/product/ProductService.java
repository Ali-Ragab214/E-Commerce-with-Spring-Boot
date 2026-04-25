package com.dailycodework.dream_shops.service.product;
import com.dailycodework.dream_shops.dto.ProductDto;
import com.dailycodework.dream_shops.dto.ProductRequest;
import com.dailycodework.dream_shops.exceptions.ResourceNotFoundException;
import com.dailycodework.dream_shops.mapper.ProductMapper;
import com.dailycodework.dream_shops.model.Category;
import com.dailycodework.dream_shops.model.Product;
import com.dailycodework.dream_shops.repository.ICategoryRepository;
import com.dailycodework.dream_shops.repository.IProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final IProductRepository productRepository;
    private final ICategoryRepository categoryRepository;
    @Override
    public ProductDto createProduct(ProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Product product = ProductMapper.toEntity(request, category);
        product = productRepository.save(product);
        return ProductMapper.toDto(product);
    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return ProductMapper.toDto(product);

    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Override
    public List<ProductDto> getProductsByCategory(String categoryName) {
        List<Product> products = productRepository.findByCategoryName(categoryName);
        return products.stream()
                .map(ProductMapper::toDto)
                .toList();

    }

    @Override
    public List<ProductDto> getProductsByBrand(String brand) {
List<Product> products = productRepository.findAll()
                .stream()
                .filter(product -> product.getBrand().equalsIgnoreCase(brand))
                .toList();

        return products.stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Override
    public List<ProductDto> getProductByCategoryAndBrand(String category, String brand) {
        List<Product> products = productRepository.findByCategoryNameAndBrand(category ,brand);
        return products.stream()
                .map(ProductMapper::toDto)
                .toList();

    }

    @Override
    public List<ProductDto> getProductByName(String name) {
       List<Product> products = productRepository.findByName(name);
        return products.stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Override
    public ProductDto updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        ProductMapper.updateEntity(product, request, category);

        product = productRepository.save(product);
        return ProductMapper.toDto(product);
    }


    @Override
    public Long countProductsByBrandAndName(String brand, String name) {
        List<Product> products = productRepository.findAll()
                .stream()
                .filter(product -> product.getBrand().equalsIgnoreCase(brand) && product.getName().equalsIgnoreCase(name))
                .toList();

        return (long) products.size();
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        productRepository.delete(product);
    }
}
