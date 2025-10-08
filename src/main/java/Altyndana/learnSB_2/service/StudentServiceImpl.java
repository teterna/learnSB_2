package Altyndana.learnSB_2.service;

import Altyndana.learnSB_2.dto.StudentDto;
import Altyndana.learnSB_2.mapper.StudentMapper;
import Altyndana.learnSB_2.models.Courses;
import Altyndana.learnSB_2.models.Student;
import Altyndana.learnSB_2.repository.CoursesRepository;
import Altyndana.learnSB_2.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentServiceImpl {
    private final StudentRepository studentRepository;
    private final CoursesRepository coursesRepository;
    private final StudentMapper studentMapper;

    public List<StudentDto> getAllStudent() {
        return studentMapper.toDtoList(studentRepository.findAll());
    }

    public StudentDto saveStudent(Student student) {
        return studentMapper.toDto(studentRepository.save(student));
    }

    public boolean deleteStudent(Long id) {
        if(studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(studentDto.getNameDto());
        student.setAge(student.getAge());

        return studentMapper.toDto(studentRepository.save(student));
    }

    public StudentDto getStudentById(Long id) {
        return studentMapper.toDto(studentRepository.findById(id).orElseThrow(()->new RuntimeException("Student didn't find")));
    }

    public StudentDto createStudentWithCourses(Student student) {
        List<Long> courseIds = student.getCourses()
                .stream()
                .map(Courses::getId)
                .toList();
        List<Courses> courses = coursesRepository.findAllById(courseIds);

        student.setCourses(courses);

        return studentMapper.toDto(studentRepository.save(student));
    }
}
