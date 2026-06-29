package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.modules.course.entities.CategoryEntity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryEntity create(CategoryEntity category) {
        return categoryRepository.save(category);
    }
}
