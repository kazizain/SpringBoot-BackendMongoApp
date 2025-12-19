package org.nisum.assignment.controller;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.nisum.assignment.document.Student;
import org.nisum.assignment.service.StudentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        return studentService.getStudent(new ObjectId(id));
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@RequestBody Student student, @PathVariable String id) {
        return studentService.updateStudent(student, new ObjectId(id));
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(new ObjectId(id));
    }
}
