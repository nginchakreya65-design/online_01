package kh.edu.istad.restfulapi_lesson.mapper;


import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;

import kh.edu.istad.restfulapi_lesson.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi_lesson.model.User;
import org.mapstruct.*;

import java.util.UUID;


@Mapper(componentModel = "spring")
public interface UserMapper {


    //write mapping logic
    //source =user entity
    //target type =user respone dto as return type

    UserRespone mapUserToUserRespone(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserCreateRequestToUser(UserUpdateRequest userUpdateRequest,
                                    @MappingTarget User user);
}
