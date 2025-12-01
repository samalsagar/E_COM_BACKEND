package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.sql.DriverManager.println;

@Service
public class CategoryServiceImpl implements CategoryService{

    long categoryId;

    private final List<Category> categories = new ArrayList<>();

    @Override
    public Category updateCategory(Category category, Long categoryId) {

        Optional<Category> optionalCategory = categories.stream()
                .filter(c-> c.getCategoryId().equals(categoryId))
                .findFirst();
        if (optionalCategory.isPresent()) {
            Category existingCategory = optionalCategory.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return existingCategory;
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category Not Found");
        }
    }

    public List<Category> getAllCategory() {
        println("Getting all categories");
        return categories;
    }

    public void CreateCategory(Category category) {
        categoryId ++;
        category.setCategoryId(categoryId);
        categories.add(category);
        println("Category created");
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category = categories.stream()
                .filter(c-> c.getCategoryId().equals(categoryId))
                .findFirst()
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Not Found"));
        categories.remove(category);
        return "Category with id " + categoryId + " deleted successfully";
    }
}
