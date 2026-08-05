package com.student.controller;



import com.student.dto.StudentDTO;
import com.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Add Student
    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(@Valid @RequestBody StudentDTO studentDTO) {

        StudentDTO savedStudent = studentService.addStudent(studentDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    // Get All Students
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents() {

        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // Get Student By Id
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {

        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // Update Student
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO) {

        return ResponseEntity.ok(studentService.updateStudent(id, studentDTO));
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudentById(id);

        return ResponseEntity.ok("Student Deleted Successfully");
    }

    @GetMapping("/search")
    public ResponseEntity<List<StudentDTO>> searchStudent(
            @RequestParam String name){
        return ResponseEntity.ok(studentService.searchStudent(name));
    }

    @GetMapping("/page")
    public ResponseEntity<Page<StudentDTO>> getStudents(
            @RequestParam int page,
            @RequestParam int size) {

        return ResponseEntity.ok(studentService.getStudents(page, size));
    }

    @GetMapping("/sort")
    public ResponseEntity<List<StudentDTO>> sortStudent(
            @RequestParam String field) {
        return ResponseEntity.ok(studentService.sortStudents(field));
    }

    @GetMapping("/test")
     public String test() {
        return "Student API Working";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Student";
    }


}








