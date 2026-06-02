package com.adhiandjava.service;

import com.adhiandjava.dto.DtoStudent;
import org.springframework.http.ResponseEntity;
import java.util.List;

public interface StudentService {
    ResponseEntity<DtoStudent> saveStudent(DtoStudent dtoStudent);
    ResponseEntity<List<DtoStudent>> getAllStudents();
    ResponseEntity<DtoStudent> getStudentById(Integer id);
    ResponseEntity<DtoStudent> updateStudent(Integer id, DtoStudent dtoStudent);
    ResponseEntity<String> deleteStudent(Integer id);
}
