package kh.edu.istad.restfulapi_lesson.service.impl;

import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;
import kh.edu.istad.restfulapi_lesson.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi_lesson.mapper.UserMapper;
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
    private final UserMapper userMapper;

    @Override
    public void deleteById(UUID id) {
User user = userRepository.findById(id)
        .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));
userRepository.delete(user);
    }
@Override
public UserRespone updateById(UUID id, UserUpdateRequest userUpdateRequest){


        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        log.info("Before mapping: {}",user);
        userMapper.mapUserCreateRequestToUser(userUpdateRequest,user);
        log.info("After mapping: {}",user);
        userRepository.save(user);
        return userMapper.mapUserToUserRespone(user);
    }

 @Override
 public UserRespone create(UserCreateRequest userCreateRequest) {

     //validate username
     if(userRepository.existsByUsername(userCreateRequest.username())){
         throw new ResponseStatusException(HttpStatus.CONFLICT,"Username already exit");
     }
     User user= userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        User saveUser = userRepository.save(user);
        log.info("After save user: {}", user.getId());

     return userMapper.mapUserToUserRespone(saveUser);

 }
 @Override
    public List<UserRespone> getAll() {
     return  userRepository.findAll()
             .stream()
             .map(userMapper::mapUserToUserRespone)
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
