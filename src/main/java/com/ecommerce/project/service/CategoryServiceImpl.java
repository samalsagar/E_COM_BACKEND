package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    long categoryId;

    private final List<Category> categories = new ArrayList<>();

    public List<Category> getAllCategory() {
        System.out.println("Getting all categories");
        return categories;
    }

    public void CreateCategory(Category category) {
        categoryId ++;
        category.setCategoryId(categoryId);
        categories.add(category);
        System.out.println("Category created");
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category category = categories.stream()
                .filter(c-> c.getCategoryId().equals(categoryId))
                .findFirst().orElse(null);

        if(category == null) {
            return "Category Not Found !!!";
        }
        categories.remove(category);
        return "Category with id " + categoryId + " deleted successfully";
    }

    public String getSagarName(){
        return "Sagar Samal";
    }

    public String getEreshaName(){
        return "Eresha Eresha";
    }


}
