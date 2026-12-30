package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

@RestController // Takes HTTP requests from client, return a JSON
@RequestMapping("/categories") // The base URL
@CrossOrigin // Lets the website call this API
public class CategoriesController
{
    // Services
    private final CategoryService categoryService;
    private final ProductService productService;

    // Constructor
    public CategoriesController(CategoryService categoryService, ProductService productService)
    {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // Get all categories
    @GetMapping
    public List<Category> getAllCategories()
    {
        return categoryService.getAllCategories();
    }

    // Get category with specific ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable int id)
    {
        // return 404 if not found or return the entity if it's found
        return ResponseEntity.of(categoryService.getCategoryById(id));
    }

    // Get all products in a category
    @GetMapping("/{categoryId}/products")
    public List<Product> getProductsByCategoryId(@PathVariable int categoryId)
    {
        return productService.listByCategoryId(categoryId);
    }

    // Create a new category (admin only)
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> createCategory(@RequestBody Category category)
    {
        Category saved = categoryService.createCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved); // 201
    }

    // Update a category (admin only)
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        return ResponseEntity.of(categoryService.updateCategory(id, category)); // 200 or 404
    }

    // Delete a category (admin only)
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        if (categoryService.getCategoryById(id).isEmpty())
        {
            return ResponseEntity.notFound().build(); // 404
        }

        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
