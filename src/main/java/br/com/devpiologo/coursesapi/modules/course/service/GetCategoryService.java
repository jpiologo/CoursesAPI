package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.modules.course.dto.GetCategoryDTO;
import br.com.devpiologo.coursesapi.modules.course.entities.CategoryEntity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<GetCategoryDTO> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> {
                    GetCategoryDTO dto = new GetCategoryDTO();
                    dto.setId(category.getId());
                    dto.setDescription(category.getDescription());
                    dto.setCreatedAt(category.getCreatedAt());
                    dto.setUpdatedAt(category.getUpdatedAt());
                    return dto;
                }).toList();
    }
}
