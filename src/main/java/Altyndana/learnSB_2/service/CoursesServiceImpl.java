package Altyndana.learnSB_2.service;

import Altyndana.learnSB_2.dto.CoursesDto;
import Altyndana.learnSB_2.mapper.CourseMapper;
import Altyndana.learnSB_2.models.Courses;
import Altyndana.learnSB_2.repository.CoursesRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CoursesServiceImpl {
    private final CoursesRepository coursesRepository;
    private final CourseMapper courseMapper;

    public List<CoursesDto> getAllCourse() {
        return courseMapper.toDtoList(coursesRepository.findAll());
    }

    public CoursesDto saveCourse(CoursesDto coursesDto) {
        Courses course = courseMapper.toEntity(coursesDto);
        Courses savedCourse = coursesRepository.save(course);
        return courseMapper.toDto(savedCourse);
    }

    public boolean deleteCourse(Long id) {
        if(coursesRepository.existsById(id)) {
            coursesRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public CoursesDto updateCourse(Long id, CoursesDto coursesDto) {
        Courses course = coursesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setName(coursesDto.getNameDto());
        course.setCredits(coursesDto.getCreditsDto());

        return courseMapper.toDto(coursesRepository.save(course));
    }

    public CoursesDto getCourseById(Long id) {
        return courseMapper.toDto(coursesRepository.findById(id).orElseThrow(()->new RuntimeException("Course not found")));
    }
}
