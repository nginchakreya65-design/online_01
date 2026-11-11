package kh.edu.istad.restfulapi_lesson.service.impl;

import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;
import kh.edu.istad.restfulapi_lesson.model.User;
import kh.edu.istad.restfulapi_lesson.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;



import kh.edu.istad.restfulapi_lesson.repository.UserRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Getter
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public void deleteById(UUID id) {
        // validate user ID
        if (!userRepository.checkById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not Found");
        }

        userRepository.deleteOne(id);
    }

 @Override
 public UserRespone create(UserCreateRequest userCreateRequest) {
     User user = new User();
     user.setUsername(userCreateRequest.username());
     user.setPassword(userCreateRequest.password());
     user.setFullname(userCreateRequest.fullname());

//manage system data
     user.setId(UUID.randomUUID());

     //3 save data
     userRepository.insertOne(user);

     //4 map data from domain
     return new UserRespone(
             user.getId(),
             user.getFullname()
     );
 }
 @Override
    public List<UserRespone> getAll() {
        return userRepository.selectAll()
                .stream()
                .map(user -> new UserRespone(user.getId(),
                        user.getFullname()))
                .toList();
    }

    @Override
    public User getById(UUID id) {
        return null;
    }



}
