package kh.edu.istad.restfulapi_lesson.service;

import kh.edu.istad.restfulapi_lesson.dto.CategoryRequest;
import kh.edu.istad.restfulapi_lesson.dto.CategoryRespone;

import java.util.List;

public interface CategoryService {
    CategoryRespone create(CategoryRequest request);
    List<CategoryRespone> getAll();
    CategoryRespone getById(Integer id);
    void deleteById(Integer id);
}
