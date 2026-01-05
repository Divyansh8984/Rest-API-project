package com.codingshuttle.youtube.LearningRESTAPIs.dto;

import com.codingshuttle.youtube.LearningRESTAPIs.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String name;
    private String email;

}
