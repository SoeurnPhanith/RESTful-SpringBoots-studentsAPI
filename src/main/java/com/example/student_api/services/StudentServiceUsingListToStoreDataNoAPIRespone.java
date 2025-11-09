package com.example.student_api.services;

import com.example.student_api.entity.StudentsEntityForList;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface StudentServiceUsingListToStoreDataNoAPIRespone {

    ResponseEntity<String> createStudent(StudentsEntityForList students);
    ResponseEntity<List<StudentsEntityForList>> getAllStudent();
    ResponseEntity<StudentsEntityForList> getStudentById(Integer id);
    ResponseEntity<StudentsEntityForList> updateStudent(StudentsEntityForList student, Integer id);
    ResponseEntity<String> deleteStudentById(Integer id);
    ResponseEntity<String> deleteAllStudent();

}
