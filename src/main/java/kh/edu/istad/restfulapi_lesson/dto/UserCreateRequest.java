package kh.edu.istad.restfulapi_lesson.dto;

public record UserCreateRequest(
        String username,
        String password,
        String fullname
) {


}
