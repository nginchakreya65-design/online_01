package kh.edu.istad.restfulapi_lesson.mapper;


import kh.edu.istad.restfulapi_lesson.dto.UserCreateRequest;
import kh.edu.istad.restfulapi_lesson.dto.UserRespone;

import kh.edu.istad.restfulapi_lesson.dto.UserUpdateRequest;
import kh.edu.istad.restfulapi_lesson.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {


    //write mapping logic
    //source =user entity
    //target type =user respone dto as return type

    @Mapping(source = "fullName", target = "fullname")
    UserRespone mapUserToUserRespone(User user);

    @Mapping(source = "fullname", target = "fullName")
    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "fullname", target = "fullName")
    void mapUserCreateRequestToUser(UserUpdateRequest userUpdateRequest,
                                    @MappingTarget User user);
}
