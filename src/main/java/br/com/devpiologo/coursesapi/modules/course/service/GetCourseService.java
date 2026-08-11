package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetCourseService {

    @Autowired
    private CourseRepository courseRepository;

    /**
     * Filtros opcionais: quando name/category não são informados, viram string
     * vazia, que casa com todos os registros no LIKE %valor%.
     */
    public List<CourseEtity> getAll(String name, String category) {
        return courseRepository.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
                name == null ? "" : name,
                category == null ? "" : category);
    }
}
