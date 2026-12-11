package kh.edu.istad.restfulapi_lesson.repository;

import kh.edu.istad.restfulapi_lesson.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByFullNameStartsWith() {
        String search = "a";
        List<User> users = userRepository.findByFullNameStartsWithIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullName());
            IO.println("--------------------------------");
        });
    }

    @Test
    void testFindByFullNameContains() {
        String search = "m";
        List<User> users = userRepository.findByFullNameContainsIgnoreCase(search);
        users.forEach(user -> {
            IO.println("Found user: " + user.getFullName());
            IO.println("--------------------------------");
        });
    }
}