package br.com.devpiologo.coursesapi.modules.course.repositories;

import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseEtity, UUID> {

    List<CourseEtity> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(String name, String category);
}
