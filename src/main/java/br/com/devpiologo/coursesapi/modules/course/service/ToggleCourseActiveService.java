package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.exceptions.CourseNotFoundException;
import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ToggleCourseActiveService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEtity toggle(UUID id) {
        var course = courseRepository.findById(id)
                .orElseThrow(CourseNotFoundException::new);

        course.setActive(!Boolean.TRUE.equals(course.getActive()));

        return courseRepository.save(course);
    }
}
