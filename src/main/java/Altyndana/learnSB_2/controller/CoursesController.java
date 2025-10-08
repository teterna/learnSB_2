package Altyndana.learnSB_2.controller;

import Altyndana.learnSB_2.dto.CoursesDto;
import Altyndana.learnSB_2.service.CoursesServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CoursesController {
    private final CoursesServiceImpl coursesService;

    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        return new ResponseEntity<>(coursesService.getAllCourse(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id){
        return new ResponseEntity<>(coursesService.getCourseById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> saveCourse(@RequestBody CoursesDto coursesDto) {
        return new ResponseEntity<>(coursesService.saveCourse(coursesDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        return new ResponseEntity<>(coursesService.deleteCourse(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id, @RequestBody CoursesDto courseDto) {
        return new ResponseEntity<>(coursesService.updateCourse(id, courseDto), HttpStatus.OK);
    }

//    @PostMapping("/batch")
//    public List<Courses> createCourses(@RequestBody List<CoursesDto> coursesDtos) {
//        return coursesService.createCourses(coursesDtos);
//    }
}
