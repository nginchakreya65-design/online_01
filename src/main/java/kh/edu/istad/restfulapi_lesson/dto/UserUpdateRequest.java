package kh.edu.istad.restfulapi_lesson.dto;

import java.util.UUID;

public record UserUpdateRequest(
        String fullname,
        UUID id

) {

}
