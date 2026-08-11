package br.com.devpiologo.coursesapi.modules.course.service;

import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import br.com.devpiologo.coursesapi.modules.course.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseEtity create(CourseEtity course) {
        course.setActive(true);
        return courseRepository.save(course);
    }
}
