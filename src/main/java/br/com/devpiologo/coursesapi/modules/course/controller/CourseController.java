package br.com.devpiologo.coursesapi.modules.course.controller;

import br.com.devpiologo.coursesapi.modules.course.dto.CreateCourseDTO;
import br.com.devpiologo.coursesapi.modules.course.dto.UpdateCourseDTO;
import br.com.devpiologo.coursesapi.modules.course.entities.CourseEtity;
import br.com.devpiologo.coursesapi.modules.course.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cursos")
public class CourseController {

    @Autowired
    private CreateCourseService createCourseService;

    @Autowired
    private GetCourseService getCourseService;

    @Autowired
    private UpdateCourseService updateCourseService;

    @Autowired
    private DeleteCourseService deleteCourseService;

    @Autowired
    private ToggleCourseActiveService toggleCourseActiveService;

    @PostMapping
    public ResponseEntity<CourseEtity> create(@Valid @RequestBody CreateCourseDTO createCourseDTO) {
        var course = CourseEtity.builder()
                .name(createCourseDTO.getName())
                .category(createCourseDTO.getCategory())
                .professor(createCourseDTO.getProfessor())
                .build();

        return ResponseEntity.ok(this.createCourseService.create(course));
    }

    @GetMapping
    public ResponseEntity<List<CourseEtity>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category) {
        return ResponseEntity.ok(this.getCourseService.getAll(name, category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseEtity> update(@PathVariable UUID id, @RequestBody UpdateCourseDTO updateCourseDTO) {
        return ResponseEntity.ok(this.updateCourseService.update(id, updateCourseDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        this.deleteCourseService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<CourseEtity> toggleActive(@PathVariable UUID id) {
        return ResponseEntity.ok(this.toggleCourseActiveService.toggle(id));
    }
}
