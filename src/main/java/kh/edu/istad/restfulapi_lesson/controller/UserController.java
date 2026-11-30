package kh.edu.istad.restfulapi_lesson.controller;


import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;

import kh.edu.istad.restfulapi_lesson.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi_lesson.model.User;
import kh.edu.istad.restfulapi_lesson.repository.UserRepository;
import kh.edu.istad.restfulapi_lesson.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PatchMapping("/{id}")
    public UserRespone updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest
            ){
        return userService.updateById(id, userUpdateRequest);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")


    public void deleteById(@PathVariable UUID id){
        userService.deleteById(id);
    }

@PostMapping
    public UserRespone craete(@RequestBody UserCreateRequest userCreateRequest){
     return userService.create(userCreateRequest);

    }


    @GetMapping
    public List<UserRespone> getAll(){
        return userService.getAll();



    }
    @GetMapping("/{id}")
    public UserRespone getById(@PathVariable UUID id){
        return userService.getById(id);
    }
}
