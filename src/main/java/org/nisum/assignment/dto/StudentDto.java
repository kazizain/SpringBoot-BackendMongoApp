package org.nisum.assignment.dto;

import lombok.Data;

@Data
public class StudentDto {
    private String id;
    private String name;
    private String email;
    private String course;
    private Integer age;
}
