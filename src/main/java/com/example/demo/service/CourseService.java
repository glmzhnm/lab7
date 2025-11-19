package com.example.demo.service;
import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.repo.CourseRepository;
import com.example.demo.mapper.CourseMapper;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository repo;
    private final CourseMapper mapper;
    public CourseDto create(CourseDto dto){
        Course course=mapper.toEntity(dto);
        return mapper.toDto(course);
    }
    public List<CourseDto> getAll(){
        return repo.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
    public CourseDto getById(Long id){
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(()-> new RuntimeException("course not found"));
    }
    public CourseDto update(Long id, CourseDto dto) {
        Course existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("course not found"));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        return mapper.toDto(repo.save(existing));
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
}
