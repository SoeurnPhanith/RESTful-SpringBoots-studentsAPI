package com.example.student_api.controllers;

import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.services.StudentServiceUsingListToStoreDataWithAPIRespone;
import com.example.student_api.utils.ApiRespone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping ("/mobileAppApiVersion3")
public class StudentsControllerUsingListToStoreDataWithAPIRespone {
    //Inject data (DI)
    private final StudentServiceUsingListToStoreDataWithAPIRespone studentService;

    @Autowired
    public StudentsControllerUsingListToStoreDataWithAPIRespone(StudentServiceUsingListToStoreDataWithAPIRespone studentService){
        this.studentService = studentService;
    }

    //create student
    @PostMapping
    public ResponseEntity<ApiRespone<StudentsEntityForList>> createStudent(@RequestBody StudentsEntityForList students){
        return studentService.createStudent(students);
    }

    //get all student
    @GetMapping
    public ResponseEntity<ApiRespone<List<StudentsEntityForList>>> getllStudent(){
        return studentService.getAllStudent();
    }

    //get student only one student follow id
    @GetMapping (path = "/{id}")
    public ResponseEntity<ApiRespone<StudentsEntityForList>> getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    //update student
    @PutMapping (path = "/{id}")
    public ResponseEntity<ApiRespone<StudentsEntityForList>> updateStudent(
            @PathVariable Integer id,
            @RequestBody StudentsEntityForList students
    ){
        return studentService.updateStudent(students, id);
    }

    //delete only one student by id
    @DeleteMapping (path = "/{id}")
    public ResponseEntity<ApiRespone<String>> deleteStudentById(@PathVariable Integer id){
        return studentService.deleteStudentById(id);
    }

    //delete all student
    @DeleteMapping
    public ResponseEntity<ApiRespone<String>> deleteAllStudent(){
        return studentService.deleteAllStudent();
    }

}
