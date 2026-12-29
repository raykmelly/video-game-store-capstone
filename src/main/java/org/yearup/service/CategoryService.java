package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service // Tells spring to manage this service as a "bean"
public class CategoryService
{
    // Repository
    private final CategoryRepository categoryRepository;

    // Constructor
    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    // Returns all the categories in the database
    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }

    // Returns the category by id (if empty then you handle the logic)
    public Optional<Category> getCategoryById(int id)
    {
        return categoryRepository.findById(id);
    }

    // Create a new category
    public Category createCategory(Category category)
    {
        category.setCategoryId(0); // 0 means the database picks the ID
        return categoryRepository.save(category);
    }

    // Updates existing category
    public Optional<Category> updateCategory(int id, Category category)
    {
        // 1. No such row? Return an empty box
        if (!categoryRepository.existsById(id))
        {
            return Optional.empty();
        }

        // 2. Stamp the ID from the URL onto the new data
        category.setCategoryId(id);

        // 3. Save (updates, because that ID exists), then box the result
        return Optional.of(categoryRepository.save(category));
    }

    // Deletes an existing category
    public void deleteCategory(int id)
    {
        categoryRepository.deleteById(id);
    }
}
