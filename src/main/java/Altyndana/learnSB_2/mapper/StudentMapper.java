package Altyndana.learnSB_2.mapper;

import Altyndana.learnSB_2.dto.StudentDto;
import Altyndana.learnSB_2.models.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "ageDto", source = "age")
    StudentDto toDto(Student student);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "age", source = "ageDto")
    Student toEntity(StudentDto studentDto);

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "ageDto", source = "age")
    List<StudentDto> toDtoList(List<Student> studentList);
}
