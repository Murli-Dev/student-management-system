package com.student.service;

import com.student.dto.StudentDTO;
import org.springframework.data.domain.Page;
/*import com.student.entity.Student;
import com.student.exception.ResourceNotFoundException;
import com.student.repository.StudentRepository;
import org.hibernate.query.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

 */

import java.util.List;

//@Service
public interface StudentService {
    StudentDTO addStudent(StudentDTO studentDTO);
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(Long id);
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);
    void deleteStudentById(Long id);
    List<StudentDTO> searchStudent(String name);
    Page<StudentDTO> getStudents(int page, int size);
    List<StudentDTO> sortStudents(String field);


  /*  @Autowired
    private StudentRepository studentRepository;

    //add student
    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    // get all students
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    // get all Students by id
    public Student getStudentById(Long id){
//        return studentRepository.findById(id).orElse(null);
        return studentRepository.findById(id).orElseThrow(()->
        new ResourceNotFoundException("Student not find with id: " +id));
    }

    //update Student
    public Student updateStudent(Long id, Student student){
        Student existingStudent = studentRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Student not find with id: " +id));

//        if(existingStudent != null){
            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setPhone(student.getPhone());
            existingStudent.setAddress(student.getAddress());

            return studentRepository.save(existingStudent);
//        }

//        return null;
    }

    // delete student
    public void deleteStudent(Long id){
        Student student = studentRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Student not find with id: " +id));
//        studentRepository.deleteById(id);
        studentRepository.delete(student);
    }

    public List<Student>searchStudent(String name){
        return studentRepository.findByNameContainingIgnoreCase(name);
    }
    public Page<Student> getStudents(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return studentRepository.findAll(pageable);
    }

    public List<Student> sortStudents(String field){

        return studentRepository.findAll(Sort.by(field));
    }
   */


}
