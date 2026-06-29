package br.com.devpiologo.coursesapi.modules.course.dto;

import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class GetCategoryDTO {
    private UUID id;
    private String description;
    private Date createdAt;
    private Date updatedAt;
}
