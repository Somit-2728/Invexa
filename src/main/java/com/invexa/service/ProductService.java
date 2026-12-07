package com.invexa.service;

import com.invexa.entity.Product;
import com.invexa.exception.ProductNotFoundException;
import com.invexa.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.invexa.entity.Category;
import com.invexa.repository.CategoryRepository;

import com.invexa.exception.CategoryNotFoundException;

import java.util.List;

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

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("product not found with id " + id));
    }

    public void deleteProductById(Long id){
        if(!productRepository.existsById(id)){
            throw new ProductNotFoundException("product not found with id " + id);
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



}
