package com.invexa.service;

import com.invexa.entity.Category;
import com.invexa.exception.CategoryAlreadyExistsException;
import com.invexa.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category addCategory(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new CategoryAlreadyExistsException(
                    "Category already exists: " + category.getName()
            );
        }

        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id " + id));
    }

    public Category updateCategory(Long id , Category updateCategory) {
        Category existingCategory = getCategoryById(id);


        if (!existingCategory.getName().equalsIgnoreCase(updateCategory.getName())
                && categoryRepository.existsByName(updateCategory.getName())) {
            throw new CategoryAlreadyExistsException("Category already exists");
        }

        existingCategory.setName(updateCategory.getName());
        existingCategory.setDescription(updateCategory.getDescription());

        return categoryRepository.save(existingCategory);
    }

    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
