package kh.edu.istad.restfulapi_lesson.service;

import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;
import kh.edu.istad.restfulapi_lesson.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi_lesson.model.User;


import java.util.List;
import java.util.UUID;

public  interface UserService {
    void deleteById(UUID id);

    UserRespone updateById(UUID id, UserUpdateRequest userUpdateRequest);

    UserRespone create(UserCreateRequest userCreateRequest);

    List<UserRespone> getAll();
    UserRespone getById(UUID id);



}
