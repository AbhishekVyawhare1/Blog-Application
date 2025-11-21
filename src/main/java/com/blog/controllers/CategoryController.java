package com.blog.controllers;

import com.blog.payloads.ApiResponse;
import com.blog.payloads.CategoryDto;
import com.blog.services.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto category = this.categoryService.createCategory(categoryDto);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }
    @PutMapping("/{category_id}")
    public ResponseEntity<CategoryDto> updateCategories(@Valid @RequestBody CategoryDto categoryDto, @PathVariable Integer category_Id) {
        CategoryDto updateCategory = this.categoryService.updateCategory(categoryDto, category_Id);
        return new ResponseEntity<>(updateCategory,HttpStatus.OK);
    }

    @DeleteMapping("/{category_Id}")
    public ResponseEntity<ApiResponse> deleteCatgoryById(@PathVariable Integer category_Id) {
        this.categoryService.deleteCategoryById(category_Id);
        return new ResponseEntity<ApiResponse>(new ApiResponse("Category is Deleted SuccessFully",false),HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {
        List<CategoryDto> allCategories = this.categoryService.getAllCategories();
        return new ResponseEntity<>(allCategories,HttpStatus.OK);
    }

    @GetMapping("/{category_Id}")
    public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Integer category_Id) {
        CategoryDto categoryById = this.categoryService.getCategoryById(category_Id);
        return new ResponseEntity<>(categoryById,HttpStatus.OK);
    }
}
