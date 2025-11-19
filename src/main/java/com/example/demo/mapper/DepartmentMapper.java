package com.example.demo.mapper;
import com.example.demo.dto.DepartmentDto;
import com.example.demo.entity.Student;
import com.example.demo.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel ="spring")
public interface DepartmentMapper {
    @Mapping(source = "students", target = "studentIds")
    public DepartmentDto toDto(Department department);
    @Mapping(source = "students", target = "studentIds")
    public Department toEntity(DepartmentDto dto);
    public default List<Long> mapStudentToIds(List<Student> students){
        if(students==null) return null;
        return students.stream().map(Student::getId).collect(Collectors.toList());
    }
}