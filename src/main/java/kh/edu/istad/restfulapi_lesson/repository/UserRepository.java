package kh.edu.istad.restfulapi_lesson.repository;

import kh.edu.istad.restfulapi_lesson.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public  interface UserRepository  extends JpaRepository<User, UUID>{
}

