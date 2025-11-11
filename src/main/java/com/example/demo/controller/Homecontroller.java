package com.example.demo.controller;
import com.example.demo.entity.*;
import com.example.demo.dto.Dto;
import com.example.demo.repo.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class Homecontroller {
    private final StudentService service;
    public Homecontroller(StudentService service){
        this.service=service;
    }
    @PostMapping
    public Dto create(@RequestBody Dto dto){
        return service.create(dto);
    }
    @GetMapping
    public List<Dto> getAllStudents(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public Dto getStudentById(@PathVariable Long id){
        return service.getById(id);
    }
    @PutMapping("/{id}")
    public Dto updateStudent(@PathVariable Long id, @RequestBody Dto dto){
        return service.update(id, dto);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        service.delete(id);
    }
}
