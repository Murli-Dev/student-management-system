package com.student.service;


import com.student.dto.StudentDTO;
import com.student.dto.UserDTO;
import com.student.entity.Student;
import com.student.entity.User;
import com.student.exception.ResourceNotFoundException;
import com.student.repository.StudentRepository;
import com.student.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    private StudentRepository studentRepository;


    @Autowired
    private ModelMapper modelMapper;

//    @Autowired
//    private PasswordEncoder passwordEncoder;


    @Override
    public StudentDTO addStudent(StudentDTO studentDTO) {
        logger.info("Adding new student:{}", studentDTO.getName());

        Student student = modelMapper.map(studentDTO, Student.class);

        Student savedStudent = studentRepository.save(student);

        logger.info("Student added successfully with ID:{}",savedStudent.getID());

        return modelMapper.map(savedStudent, StudentDTO.class);
    }

    @Override
    public List<StudentDTO> getAllStudents() {

        List<Student> students = studentRepository.findAll();

        return students.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        logger.info("Fetching student with ID:{}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id : " + id));

        logger.info("Student found:{}",student.getName());

        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {

        logger.info("Updating student with ID:{}", id);

        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id : " + id));

        existingStudent.setName(studentDTO.getName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setCourse(studentDTO.getCourse());
        existingStudent.setPhone(studentDTO.getPhone());
        existingStudent.setAddress(studentDTO.getAddress());

        Student updatedStudent = studentRepository.save(existingStudent);

        logger.info("Student updated successfully.");

        return modelMapper.map(updatedStudent, StudentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        logger.info("Deleting student with ID:{}", id);

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id : " + id));

        studentRepository.delete(student);
        logger.info("Student deleted successfully.");
    }

      @Override
    public List<StudentDTO> searchStudent(String name){
        logger.info("Searching students by name:{}",name);
        List<Student> students = studentRepository.findByNameContainingIgnoreCase(name);
        return  students.stream()
                .map(student -> modelMapper.map(student,StudentDTO.class))
                .collect(Collectors.toList());
    }
// pagination
    @Override
    public Page<StudentDTO> getStudents(int page, int size) {
        logger.info("Fetching  page:{}, size:{}", page, size);

        Pageable pageable = PageRequest.of(page, size);

        Page<Student> studentPage = studentRepository.findAll(pageable);

        return studentPage.map(student ->
                modelMapper.map(student, StudentDTO.class));
    }
    @Override
    public List<StudentDTO> sortStudents(String field){
        logger.info("Sorting students by field:{}",field);
        List<Student> students = studentRepository.findAll(Sort.by(Sort.Direction.ASC,field));

      return students.stream()
              .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());

    }
}
