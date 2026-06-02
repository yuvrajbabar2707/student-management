package com.adhiandjava.controller;

import com.adhiandjava.dto.DtoStudent;
import com.adhiandjava.service.ImpStudent;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student/info")
public class StudentController {

    @Autowired
    ImpStudent impStudent;

    // USER can register student
    @PostMapping("/register")
    public ResponseEntity<DtoStudent> saveStudent(@Valid @RequestBody DtoStudent dtoStudent) {
        return impStudent.saveStudent(dtoStudent);
    }

    // ADMIN only
    @GetMapping("/all")
    public ResponseEntity<List<DtoStudent>> getAllStudents() {
        return impStudent.getAllStudents();
    }

    // ADMIN only
    @GetMapping("/{id}")
    public ResponseEntity<DtoStudent> getStudentById(@PathVariable Integer id) {
        return impStudent.getStudentById(id);
    }

    // ADMIN only
    @PutMapping("/update/{id}")
    public ResponseEntity<DtoStudent> updateStudent(@PathVariable Integer id,
                                                    @Valid @RequestBody DtoStudent dtoStudent) {
        return impStudent.updateStudent(id, dtoStudent);
    }

    // ADMIN only
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        return impStudent.deleteStudent(id);
    }
}
