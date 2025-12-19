package org.nisum.assignment.service;

import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.nisum.assignment.ServiceRepository.StudentRepository;
import org.nisum.assignment.document.Student;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public Student addStudent(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }

    public Student getStudent(ObjectId id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public Student updateStudent(Student student, ObjectId id) {
        Student existing = getStudent(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setCourse(student.getCourse());
        existing.setAge(student.getAge());
        return studentRepository.save(existing);
    }

    public void deleteStudent(ObjectId id) {
        studentRepository.deleteById(id);
    }
}
