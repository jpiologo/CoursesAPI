package br.com.devpiologo.coursesapi.modules.course.controller;

import br.com.devpiologo.coursesapi.modules.course.dto.CreateCategoryDTO;
import br.com.devpiologo.coursesapi.modules.course.dto.GetAllCategoriesResponseDTO;
import br.com.devpiologo.coursesapi.modules.course.dto.GetCategoryDTO;
import br.com.devpiologo.coursesapi.modules.course.entities.CategoryEntity;
import br.com.devpiologo.coursesapi.modules.course.service.CreateCategoryService;
import br.com.devpiologo.coursesapi.modules.course.service.GetCategoryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CreateCategoryService createCategoryService;

    @Autowired
    private GetCategoryService getCategoryService;

    @GetMapping
    public ResponseEntity<GetAllCategoriesResponseDTO> getAllCategories() {
        var categories = getCategoryService.getAll();
        return ResponseEntity.ok(new  GetAllCategoriesResponseDTO(categories));
    }

    @PostMapping
    public CategoryEntity create(@Valid @RequestBody CreateCategoryDTO createCategoryDTO, HttpServletRequest request) {
        var categoryEntity = CategoryEntity.builder()
                .description(createCategoryDTO.getDescription())
                .build();

        return this.createCategoryService.create(categoryEntity);
    }
}
