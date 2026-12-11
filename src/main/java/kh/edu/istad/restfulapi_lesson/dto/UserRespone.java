package kh.edu.istad.restfulapi_lesson.dto;

import lombok.Builder;

import java.util.UUID;
@Builder
public record UserRespone(
        UUID id,
       String fullname,
        String username,
        Boolean isActive
) {


}
