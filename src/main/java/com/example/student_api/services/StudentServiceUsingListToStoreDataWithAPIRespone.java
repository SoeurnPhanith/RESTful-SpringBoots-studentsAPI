package com.example.student_api.services;

import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.utils.ApiRespone;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentServiceUsingListToStoreDataWithAPIRespone {

    ResponseEntity<ApiRespone<StudentsEntityForList>> createStudent(StudentsEntityForList students);
    ResponseEntity<ApiRespone<List<StudentsEntityForList>>> getAllStudent();
    ResponseEntity<ApiRespone<StudentsEntityForList>> getStudentById(Integer id);
    ResponseEntity<ApiRespone<StudentsEntityForList>> updateStudent(StudentsEntityForList students, Integer id);
    ResponseEntity<ApiRespone<String>> deleteStudentById(Integer id);
    ResponseEntity<ApiRespone<String>> deleteAllStudent();

}
