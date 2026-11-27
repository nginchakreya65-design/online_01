package kh.edu.istad.restfulapi_lesson.service.impl;

import kh.edu.istad.restfulapi_lesson.dto.CategoryRequest;
import kh.edu.istad.restfulapi_lesson.dto.CategoryRespone;
import kh.edu.istad.restfulapi_lesson.model.Category;
import kh.edu.istad.restfulapi_lesson.repository.CategoryRepository;
import kh.edu.istad.restfulapi_lesson.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServisempl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryRespone create(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setIcon(request.icon());
        return toResponse(categoryRepository.save(category));
    }

    @Override
    public List<CategoryRespone> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public CategoryRespone getById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category not found with id: " + id));
        return toResponse(category);
    }

    @Override
    public void deleteById(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }

    private CategoryRespone toResponse(Category category) {
        return new CategoryRespone(category.getId(), category.getName(), category.getIcon());
    }
}