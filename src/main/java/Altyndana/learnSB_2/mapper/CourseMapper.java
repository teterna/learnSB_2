package Altyndana.learnSB_2.mapper;

import Altyndana.learnSB_2.dto.CoursesDto;
import Altyndana.learnSB_2.models.Courses;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "creditsDto", source = "credits")
    CoursesDto toDto(Courses courses);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "credits", source = "creditsDto")
    Courses toEntity(CoursesDto coursesDto);

    List<CoursesDto> toDtoList(List<Courses> coursesList);
}
