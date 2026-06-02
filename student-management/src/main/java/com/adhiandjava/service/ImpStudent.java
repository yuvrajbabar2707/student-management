package com.adhiandjava.service;

import com.adhiandjava.dto.DtoStudent;
import com.adhiandjava.entity.Student;
import com.adhiandjava.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ImpStudent implements StudentService {

    @Autowired
    StudentRepository sp;

    @Override
    public ResponseEntity<DtoStudent> saveStudent(DtoStudent dto) {
        Student s = convertToEntity(dto);
        Student saved = sp.save(s);
        return new ResponseEntity<>(convertToDto(saved), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<DtoStudent>> getAllStudents() {
        List<Student> students = sp.findAll();
        List<DtoStudent> dtoList = new ArrayList<>();
        for (Student s : students) dtoList.add(convertToDto(s));
        return new ResponseEntity<>(dtoList, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<DtoStudent> getStudentById(Integer id) {
        Optional<Student> optional = sp.findById(id);
        if (optional.isPresent())
            return new ResponseEntity<>(convertToDto(optional.get()), HttpStatus.OK);
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<DtoStudent> updateStudent(Integer id, DtoStudent dto) {
        Optional<Student> optional = sp.findById(id);
        if (optional.isPresent()) {
            Student s = convertToEntity(dto);
            s.setStudentId(id);
            return new ResponseEntity<>(convertToDto(sp.save(s)), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> deleteStudent(Integer id) {
        Optional<Student> optional = sp.findById(id);
        if (optional.isPresent()) {
            sp.deleteById(id);
            return new ResponseEntity<>("Student deleted successfully!", HttpStatus.OK);
        }
        return new ResponseEntity<>("Student not found!", HttpStatus.NOT_FOUND);
    }

    private Student convertToEntity(DtoStudent dto) {
        Student s = new Student();
        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setFullName(dto.getFullName());
        s.setEmail(dto.getEmail());
        s.setMobileNumber(dto.getMobileNumber());
        s.setGender(dto.getGender());
        s.setAge(dto.getAge());
        s.setCity(dto.getCity());
        s.setState(dto.getState());
        s.setCountry(dto.getCountry());
        s.setAddress(dto.getAddress());
        s.setCollegeName(dto.getCollegeName());
        s.setCourse(dto.getCourse());
        s.setDepartment(dto.getDepartment());
        s.setFees(dto.getFees());
        s.setMarks(dto.getMarks());
        s.setPercentage(dto.getPercentage());
        s.setGrade(dto.getGrade());
        s.setActive(dto.getActive());
        s.setAdmissionDate(dto.getAdmissionDate());
        s.setBirthDate(dto.getBirthDate());
        return s;
    }

    private DtoStudent convertToDto(Student s) {
        DtoStudent dto = new DtoStudent();
        dto.setId(s.getStudentId());
        dto.setFirstName(s.getFirstName());
        dto.setLastName(s.getLastName());
        dto.setFullName(s.getFullName());
        dto.setEmail(s.getEmail());
        dto.setMobileNumber(s.getMobileNumber());
        dto.setGender(s.getGender());
        dto.setAge(s.getAge());
        dto.setCity(s.getCity());
        dto.setState(s.getState());
        dto.setCountry(s.getCountry());
        dto.setAddress(s.getAddress());
        dto.setCollegeName(s.getCollegeName());
        dto.setCourse(s.getCourse());
        dto.setDepartment(s.getDepartment());
        dto.setFees(s.getFees());
        dto.setMarks(s.getMarks());
        dto.setPercentage(s.getPercentage());
        dto.setGrade(s.getGrade());
        dto.setActive(s.getActive());
        dto.setAdmissionDate(s.getAdmissionDate());
        dto.setBirthDate(s.getBirthDate());
        return dto;
    }
}
