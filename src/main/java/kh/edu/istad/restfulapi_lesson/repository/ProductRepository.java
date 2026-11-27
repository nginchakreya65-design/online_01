package kh.edu.istad.restfulapi_lesson.repository;

import kh.edu.istad.restfulapi_lesson.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
