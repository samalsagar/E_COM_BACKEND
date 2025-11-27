package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CategoryService {
    List<Category> getAllCategory();
    void CreateCategory(Category category);
    String deleteCategory(Long categoryId);
}
