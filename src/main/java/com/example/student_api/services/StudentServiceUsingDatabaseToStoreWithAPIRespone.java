package com.example.student_api.services;

import com.example.student_api.entity.StudentsEntityForDatabase;
import com.example.student_api.utils.ApiRespone;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public interface StudentServiceUsingDatabaseToStoreWithAPIRespone {

    ResponseEntity<ApiRespone<StudentsEntityForDatabase>> createStudent(StudentsEntityForDatabase students);
    ResponseEntity<ApiRespone<List<StudentsEntityForDatabase>>> getAllStudent();
    ResponseEntity<ApiRespone<Optional<StudentsEntityForDatabase>>> getStudentById(Integer id);
    ResponseEntity<ApiRespone<StudentsEntityForDatabase>> updateStudent(Integer id, StudentsEntityForDatabase students);
    ResponseEntity<ApiRespone<String>> deleteStudentById(Integer id);
    ResponseEntity<ApiRespone<String>> deleteAllStudent();

}
