package kh.edu.istad.restfulapi_lesson.controller;

import kh.edu.istad.restfulapi_lesson.dto.CategoryRequest;
import kh.edu.istad.restfulapi_lesson.dto.CategoryRespone;
import kh.edu.istad.restfulapi_lesson.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryRespone create(@RequestBody CategoryRequest request) {
        return categoryService.create(request);
    }

    @GetMapping
    public List<CategoryRespone> getAll() {
        return categoryService.getAll();
    }

    @GetMapping("/{id}")
    public CategoryRespone getById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }
}
