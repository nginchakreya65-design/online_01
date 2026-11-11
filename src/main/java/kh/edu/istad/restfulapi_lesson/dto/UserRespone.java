package kh.edu.istad.restfulapi_lesson.dto;

import java.util.UUID;

public record UserRespone(
        UUID id,
        String fullname
) {
}
