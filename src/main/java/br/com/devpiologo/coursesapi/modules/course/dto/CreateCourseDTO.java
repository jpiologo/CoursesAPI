package br.com.devpiologo.coursesapi.modules.course.dto;

import br.com.devpiologo.coursesapi.modules.course.entities.CategoryEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class CreateCourseDTO {

    @NotBlank
    private String name;

    @NotNull
    @Size(min = 1)
    private List<UUID> categoryIds;

}
