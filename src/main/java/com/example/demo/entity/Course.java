package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="courses")
@Entity
public class Course {
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private int price;
    @ManyToMany(mappedBy= "courses")
    private List<Student> students= new ArrayList<>();
}
