package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;


/*
Add CRUD methods to categoryService
Will go to categoriesController class next to implement Post,Put,Update,Delete
 */
@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // get all categories
        // return value -- categoryRepository
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // get category by id
        //Must have categoryId inside findById parameters
        //Throw Status exception if the category isnt found
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND
                        , String.format("Category with id %d not found", categoryId)));
    }

    public Category create(Category category)
    {
        // create a new category
        //.save to save category to database
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {

        //Initialize the existingCategory variable
        //Add orElseThrow() ->
        //Makes the missing-category return 404 instead of 500
        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND
                        ,"Category with id " + categoryId + " not found"));

        //Set the new name for the existing category
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        // update category and return the updated category
        return categoryRepository.save(existingCategory);
    }

    public void delete(int categoryId)
    {
        // delete category
        categoryRepository.deleteById(categoryId);
    }
}
