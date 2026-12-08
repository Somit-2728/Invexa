
package com.invexa.service;

import com.invexa.entity.Product;
import com.invexa.entity.Category;
import com.invexa.exception.ProductNotFoundException;
import com.invexa.exception.CategoryNotFoundException;
import com.invexa.repository.ProductRepository;
import com.invexa.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Product addProduct(Product product) {

        if (product.getCategory() == null ||
                product.getCategory().getId() == null) {
            throw new IllegalArgumentException("Category ID is required");
        }

        Long categoryId = product.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found with id " + categoryId
                        ));

        product.setCategory(category);

        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "product not found with id " + id
                        ));
    }

    public void deleteProductById(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(
                    "product not found with id " + id
            );
        }

        productRepository.deleteById(id);
    }

    public Product updateProduct(Long id, Product updatedProduct) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "product not found with id " + id
                        ));

        if (updatedProduct.getCategory() == null ||
                updatedProduct.getCategory().getId() == null) {
            throw new IllegalArgumentException("Category ID is required");
        }

        Long categoryId = updatedProduct.getCategory().getId();

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found with id " + categoryId
                        ));

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setQuantity(updatedProduct.getQuantity());
        existingProduct.setCategory(category);

        return productRepository.save(existingProduct);
    }

    // Pagination and sorting
    public Page<Product> getProductsWithPagination(
            int page, int size, String sortBy, String direction) {

        return productRepository.findAll(
                createPageable(page, size, sortBy, direction)
        );
    }

    // Search products by name
    public Page<Product> searchProducts(
            String name, int page, int size) {

        Pageable pageable = createPageable(page, size, "id", "asc");

        return productRepository.findByNameContainingIgnoreCase(
                name, pageable
        );
    }

    // Filter products by category
    public Page<Product> getProductsByCategory(
            Long categoryId, int page, int size) {

        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(
                    "Category not found with id " + categoryId
            );
        }

        Pageable pageable = createPageable(page, size, "id", "asc");

        return productRepository.findByCategory_Id(
                categoryId, pageable
        );
    }

    public List<Product> getLowStockProducts(Integer threshold) {

        if (threshold == null || threshold < 0) {
            throw new IllegalArgumentException(
                    "Stock threshold cannot be negative"
            );
        }

        return productRepository.findByQuantityLessThanEqual(threshold);
    }

    private Pageable createPageable(
            int page, int size, String sortBy, String direction) {

        // Validate page number and page size
        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be non-negative and size must be between 1 and 100"
            );
        }

        // Validate sorting field
        if (sortBy == null || sortBy.isBlank()) {
            throw new IllegalArgumentException(
                    "Sort field is required"
            );
        }

        Set<String> allowedFields =
                Set.of("id", "name", "price", "quantity");

        if (!allowedFields.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy
            );
        }

        // Validate sorting direction
        if (direction == null || direction.isBlank()) {
            throw new IllegalArgumentException(
                    "Sort direction is required"
            );
        }

        Sort.Direction sortDirection =
                Sort.Direction.fromString(direction);

        // Create and return Pageable object
        return PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );
    }
}
