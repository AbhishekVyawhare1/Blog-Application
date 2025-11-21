package com.blog.services;

import com.blog.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {

    //create
    CategoryDto createCategory(CategoryDto categoryDto);

    //update
    CategoryDto updateCategory(CategoryDto categoryDto, Integer category_Id);

    //get
    List<CategoryDto> getAllCategories();

    //getById
    CategoryDto getCategoryById(Integer category_id);

    //delete by Id
    void deleteCategoryById(Integer category_id);
}
