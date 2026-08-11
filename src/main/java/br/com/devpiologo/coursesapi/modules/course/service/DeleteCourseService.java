package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.exceptions.CourseNotFoundException;
import br.com.devpiologo.coursesapi.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeleteCourseService {

    @Autowired
    private CourseRepository courseRepository;

    public void delete(UUID id) {
        var course = courseRepository.findById(id)
                .orElseThrow(CourseNotFoundException::new);

        courseRepository.delete(course);
    }
}
