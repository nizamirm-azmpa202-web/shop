package az.itbrains.shop.controllers;

import az.itbrains.shop.models.Category;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import az.itbrains.shop.repositories.CategoryRepository;

import java.util.List;

@RestController
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }


    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAll(){
        List<Category> categories= categoryRepository.findAll();

        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
}
