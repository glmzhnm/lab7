package com.example.demo.service;
import com.example.demo.dto.Dto;
import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){this.repo=repo;}
    public Dto toDto(Student student){
        return Dto.builder()
                .id(student.getId())
                .name(student.getName())
                .surname(student.getSurname())
                .age(student.getAge())
                .build();
    }
    public Student toEntity(Dto dto){
        return Student.builder()
                .id(dto.getId())
                .name(dto.getName())
                .surname(dto.getName())
                .age(dto.getAge())
                .build();
    }
    public Dto create(Dto dto){
        Student saved=repo.save(toEntity(dto));
        return toDto(saved);
    }
    public List<Dto> getAll(){
        return repo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    public Dto getById(Long id){
        Student student = repo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        return toDto(student);
    }
    public Dto update(Long id, Dto dto){
        Student existing = repo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    existing.setName(dto.getName());
    existing.setSurname(dto.getSurname());
    existing.setAge(dto.getAge());
    return toDto(repo.save(existing));
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
}
