package com.blog.services.impl;

import com.blog.entities.Category;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CategoryDto;
import com.blog.repositories.CategoryRepository;
import com.blog.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = this.dtoToEntity(categoryDto);
        Category save = this.categoryRepository.save(category);
        return this.entityToDto(save);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Integer category_Id) {
        Category categoryid = this.categoryRepository.findById(category_Id)
                .orElseThrow(()-> new ResourceNotFoundException("Category Id Not Found"));
        Category category = new Category();
        if(categoryDto.getCategoryTitle() != null) category.setCategoryTitle(categoryDto.getCategoryTitle());
        if(categoryDto.getCategoryDescription() != null) category.setCategoryDescription((categoryDto.getCategoryDescription()));

        Category save = this.categoryRepository.save(category);
        return this.entityToDto(save);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = this.categoryRepository.findAll();
        List<CategoryDto> collect = categories.stream().map(category -> this.entityToDto(category)).collect(Collectors.toList());
        return collect;
    }

    @Override
    public CategoryDto getCategoryById(Integer category_id) {
        Category category = this.categoryRepository.findById(category_id).orElseThrow(() -> new ResourceNotFoundException("Category Id Not Found"));
        return this.entityToDto(category);
    }

    @Override
    public void deleteCategoryById(Integer category_id) {
        Category category = this.categoryRepository.findById(category_id).orElseThrow(() -> new ResourceNotFoundException("Category Id Not Found"));
        this.categoryRepository.delete(category);
    }

    public Category dtoToEntity(CategoryDto categoryDto) {
        Category category = this.modelMapper.map(categoryDto, Category.class);
        return category;
    }

    public CategoryDto entityToDto(Category category) {
        CategoryDto categoryDto = this.modelMapper.map(category, CategoryDto.class);
        return categoryDto;
    }
}
