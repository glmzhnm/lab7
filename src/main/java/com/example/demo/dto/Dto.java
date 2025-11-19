package com.example.demo.dto;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dto {
    private String name;
    private String surname;
    private int age;
    private Long departmentId;
    private List<Long> courseids;
}
