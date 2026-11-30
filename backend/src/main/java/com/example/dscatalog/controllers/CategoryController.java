package com.example.dscatalog.controllers;

import com.example.dscatalog.dtos.CategoryDTO;
import com.example.dscatalog.services.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public ResponseEntity<List<CategoryDTO>> findAll() {
        List<CategoryDTO> dtos = categoryService.findAll();
        return ResponseEntity.ok().body(dtos);
    }
}
