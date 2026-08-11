package br.com.devpiologo.coursesapi.modules.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateCourseDTO {

    @NotBlank(message = "O campo [name] é obrigatório")
    private String name;

    @NotBlank(message = "O campo [category] é obrigatório")
    private String category;

    @NotBlank(message = "O campo [professor] é obrigatório")
    private String professor;
}
