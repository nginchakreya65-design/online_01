package kh.edu.istad.restfulapi_lesson.repository;

import kh.edu.istad.restfulapi_lesson.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
