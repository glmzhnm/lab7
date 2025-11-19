package com.example.demo.service;
import lombok.RequiredArgsConstructor;
import com.example.demo.repo.DepartmentRepository;
import com.example.demo.dto.DepartmentDto;
import com.example.demo.entity.Department;
import com.example.demo.mapper.DepartmentMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository repo;
    private final DepartmentMapper mapper;
    public DepartmentDto create(DepartmentDto dto){
        Department dep=mapper.toEntity(dto);
        return mapper.toDto(dep);
    }
    public List<DepartmentDto> getAll(){
        return repo.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }
    public DepartmentDto getById(Long id){
        return repo.findById(id)
                .map(mapper::toDto)
                .orElseThrow(()->new RuntimeException("department not found"));
    }
    public DepartmentDto update(Long id, DepartmentDto dto){
        Department dep = repo.findById(id)
                .orElseThrow(()->new RuntimeException("dep not found"));
        return mapper.toDto(repo.save(dep));
    }
    public void delete(Long id){
        repo.deleteById(id);
    }
}
