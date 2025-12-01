package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import java.util.List;


public interface CategoryService {
    Category updateCategory(Category category, Long categoryId);
    List<Category> getAllCategory();
    void CreateCategory(Category category);
    String deleteCategory(Long categoryId);

}
