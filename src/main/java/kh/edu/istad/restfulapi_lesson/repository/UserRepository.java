package kh.edu.istad.restfulapi_lesson.repository;

import kh.edu.istad.restfulapi_lesson.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public  interface UserRepository  extends JpaRepository<User, UUID>{

    //Deride Query Method
    boolean existsByUsername(String username);


    Optional<User> findByUsername(String username);

    List<User> findByFullNameStartsWithIgnoreCase(String fullname);

    List<User> findByFullNameContainsIgnoreCase(String fullname);
}

