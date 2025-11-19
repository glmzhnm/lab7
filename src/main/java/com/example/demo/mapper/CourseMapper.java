package com.example.demo.mapper;
import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import java.util.stream.Collectors;
@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mapping(source = "students", target = "studentIds")
    public CourseDto toDto(Course course);
    @Mapping(source = "studentIds", target = "students")
    public Course toEntity(CourseDto dto);

    public default List<Long> mapStudentsToIds(List<Student> students){
        if(students==null) return null;
        return students.stream().map(Student::getId).collect(Collectors.toList());
    }
}
