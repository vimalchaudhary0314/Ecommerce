package com.vimal.ecom.services.admin.category;

import java.util.List;

import com.vimal.ecom.dto.CategoryDto;
import com.vimal.ecom.model.Category;

public interface CategoryService {
	 Category createCategory(CategoryDto categoryDto);
	 List<Category> getAllCategory();
}
