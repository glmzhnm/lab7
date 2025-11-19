package com.example.demo.dto;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class DepartmentDto {
    private Long id;
    private String title;
    private List<Long> studentIds;
}
