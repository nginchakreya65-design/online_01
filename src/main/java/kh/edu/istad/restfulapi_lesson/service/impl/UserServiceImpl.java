package kh.edu.istad.restfulapi_lesson.service.impl;

import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;
import kh.edu.istad.restfulapi_lesson.model.User;
import kh.edu.istad.restfulapi_lesson.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;



import kh.edu.istad.restfulapi_lesson.repository.UserRepository;

import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Getter
@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public void deleteById(UUID id) {
    }

 @Override
 public UserRespone create(UserCreateRequest userCreateRequest) {
        User user= new User();
        user.setUsername(userCreateRequest.username());
        user.setFullName(userCreateRequest.fullname());
        user.setPassword(userCreateRequest.password());
        user.setIsActive(true);

        User saveUser = userRepository.save(user);
return  UserRespone.builder()
        .id(user.getId())
             .fullname(user.getFullName())
             .isActive(user.getIsActive())
             .build() ;

 }
 @Override
    public List<UserRespone> getAll() {
     return  userRepository.findAll()
             .stream()
             .map(user -> UserRespone.builder()
                     .id(user.getId())
                     .fullname(user.getFullName())
                     .isActive(user.getIsActive())
                     .build())
             .toList();

 }

    @Override
    public UserRespone getById(UUID id) {
        return userRepository.findById(id)
                .map(user-> UserRespone.builder()
                        .id(user.getId())
                        .fullname(user.getFullName())
                        .isActive(user.getIsActive())
                        .build())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"user noot found"));
    }



}
