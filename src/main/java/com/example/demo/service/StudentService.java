package com.example.demo.service;
import com.example.demo.dto.Dto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Department;
import com.example.demo.entity.Student;
import com.example.demo.mapper.StudentMapper;
import com.example.demo.repo.CourseRepository;
import com.example.demo.repo.DepartmentRepository;
import com.example.demo.repo.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repo;
    private final StudentMapper mapper;
    private final CourseRepository courseRepo;
    private final DepartmentRepository depRepo;
    public StudentService(StudentRepository repo,
                          StudentMapper mapper,
                          CourseRepository courseRepo,
                          DepartmentRepository depRepo ){
        this.repo=repo;
        this.mapper = mapper;
        this.courseRepo=courseRepo;
        this.depRepo=depRepo;
    }
    public Dto create(Dto dto){
        Student student = mapper.toEntity(dto);

        if(dto.getDepartmentId() !=null){
            Department dep = depRepo.findById(dto.getDepartmentId())
                    .orElseThrow(()->new RuntimeException("department not found"));
            student.setDepartment(dep);
        }
        if(dto.getCourseids() !=null){
            List<Course> courses=courseRepo.findAllById(dto.getCourseids());
            student.setCourses(courses);
        }
        return mapper.toDto(repo.save(student));
    }


    public List<Dto> getAll(){
        return repo.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public Dto getById(Long id){
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("student not found"));
    }

    public Dto update(Long id, Dto dto) {
        Student existing = repo.findById(id).
                orElseThrow(() -> new RuntimeException("Student not found"));
        existing.setName(dto.getName());
        existing.setSurname(dto.getSurname());
        existing.setAge(dto.getAge());
        if (dto.getDepartmentId() != null) {
            Department dep = depRepo.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("department not found"));
            existing.setDepartment(dep);
        }
        if (dto.getCourseids() != null) {
            List<Course> courses = courseRepo.findAllById(dto.getCourseids());
            existing.setCourses(courses);
        }
        return mapper.toDto(repo.save(existing));
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
}
