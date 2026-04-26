package com.example.student_backend.sevice;

import com.example.student_backend.entity.Student;
import com.example.student_backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student>getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id); // throws if not found
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setGrade(updatedStudent.getGrade());
        return studentRepository.save(existing);
    }
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

}
