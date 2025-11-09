package com.example.student_api.controllers;

import com.example.student_api.entity.StudentsEntityForDatabase;
import com.example.student_api.services.service_implement.StudentServiceUsingDatabaseToStoreWithAPIResponeImplement;
import com.example.student_api.utils.ApiRespone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping ("/mobileAppApiVersion4")
public class StudentControllerUsingDatabaseToStoreDataWithAPIRespone {

    //injection data from service
    private final StudentServiceUsingDatabaseToStoreWithAPIResponeImplement studentService;

    @Autowired
    public StudentControllerUsingDatabaseToStoreDataWithAPIRespone(StudentServiceUsingDatabaseToStoreWithAPIResponeImplement studentService) {
        this.studentService = studentService;
    }

    //post data into database
    @PostMapping
    public ResponseEntity<ApiRespone<StudentsEntityForDatabase>> createStudents(@RequestBody StudentsEntityForDatabase student){
        return studentService.createStudent(student);
    }

    //get all data from database
    @GetMapping
    public ResponseEntity<ApiRespone<List<StudentsEntityForDatabase>>> getAllStudent(){
        return studentService.getAllStudent();
    }

    //get student by id
    @GetMapping (path = "/{id}")
    public ResponseEntity<ApiRespone<Optional<StudentsEntityForDatabase>>> getStudentById(
            @PathVariable Integer id
    ){
        return studentService.getStudentById(id);
    }

    //update student
    @PutMapping ("/{id}")
    public ResponseEntity<ApiRespone<StudentsEntityForDatabase>> updateStudent(
            @PathVariable Integer id,
            @RequestBody StudentsEntityForDatabase students
    ){
        return studentService.updateStudent(id,students);
    }

    //delete student by id
    @DeleteMapping ("/{id}")
    public ResponseEntity<ApiRespone<String>> deleteStudentById(@PathVariable Integer id){
        return studentService.deleteStudentById(id);
    }

    //delete all data
    @DeleteMapping
    public ResponseEntity<ApiRespone<String>> deleteAllStudents(){
        return studentService.deleteAllStudent();
    }



}
