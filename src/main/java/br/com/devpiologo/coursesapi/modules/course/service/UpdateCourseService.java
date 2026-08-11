package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.exceptions.CourseNotFoundException;
import br.com.devpiologo.coursesapi.modules.course.dto.UpdateCourseDTO;
import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UpdateCourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEtity update(UUID id, UpdateCourseDTO updateCourseDTO) {
        var course = courseRepository.findById(id)
                .orElseThrow(CourseNotFoundException::new);

        if (updateCourseDTO.getName() != null && !updateCourseDTO.getName().isBlank()) {
            course.setName(updateCourseDTO.getName());
        }

        if (updateCourseDTO.getCategory() != null && !updateCourseDTO.getCategory().isBlank()) {
            course.setCategory(updateCourseDTO.getCategory());
        }

        if (updateCourseDTO.getProfessor() != null && !updateCourseDTO.getProfessor().isBlank()) {
            course.setProfessor(updateCourseDTO.getProfessor());
        }

        return courseRepository.save(course);
    }
}
