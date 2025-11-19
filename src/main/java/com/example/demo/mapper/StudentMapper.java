package com.example.demo.mapper;
import com.example.demo.dto.Dto;
import com.example.demo.entity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel ="spring")
public interface StudentMapper {
    @Mapping(source="department.id", target = "departmentId")
    @Mapping(source="course.id", target = "courseId")
    public Dto toDto(Student student);
    @Mapping(source="department.id", target = "departmentId")
    @Mapping(source="course.id", target = "courseId")
    public Student toEntity(Dto toDto);
    public default List<Long> mapCoursesToIds(List<Course> courses) {
        if (courses == null) return null;
        return courses.stream().map(Course:: getId).collect(Collectors.toList());
    }
    public default List<Course> mapIdsToCourses(List<Long> ids){
        if(ids == null) return null;
        return ids.stream().map(id->Course.builder().id(id).build()).collect(Collectors.toList());
    }
    public default Department mapDepartmentIdToDepartment(Long id){
        if(id==null) return null;
        return Department .builder().id(id).build();
    }
}
