package br.com.devpiologo.coursesapi.modules.course.dto;

import lombok.Data;

import java.util.List;

@Data
public class GetAllCategoriesResponseDTO {
    private List<GetCategoryDTO> categories;

    public GetAllCategoriesResponseDTO(List<GetCategoryDTO> categories) {
        this.categories = categories;
    }
}
