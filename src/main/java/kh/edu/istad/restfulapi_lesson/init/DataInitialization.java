package kh.edu.istad.restfulapi_lesson.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.restfulapi_lesson.model.User;
import kh.edu.istad.restfulapi_lesson.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitialization {
    private final UserRepository userRepository;

    @PostConstruct
    void init() {
        if (userRepository.count() == 0) {
            User user = new User();
            user.setFullName("Administrator");
            user.setPassword("qwrr");
            user.setUsername("kiki");
            user.setIsActive(true);

            User user2 = new User();
            user2.setFullName("Administrator");
            user2.setPassword("qwrr");
            user2.setUsername("mimi");
            user2.setIsActive(true);

            userRepository.save(user);
            userRepository.save(user2);
        }
    }
}