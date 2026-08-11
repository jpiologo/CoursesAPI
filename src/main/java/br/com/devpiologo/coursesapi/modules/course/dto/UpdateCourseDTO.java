package br.com.devpiologo.coursesapi.modules.course.dto;

import lombok.Data;

/**
 * Todos os campos são opcionais: apenas os que vierem preenchidos no body
 * são atualizados. O campo [active] não faz parte deste DTO de propósito,
 * pois só pode ser alterado pela rota PATCH /cursos/{id}/active.
 */
@Data
public class UpdateCourseDTO {

    private String name;

    private String category;

    private String professor;
}
