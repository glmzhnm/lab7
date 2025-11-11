package com.example.demo.dto;
import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dto {
    private Long id;
    private String name;
    private String surname;
    private int age;
}
