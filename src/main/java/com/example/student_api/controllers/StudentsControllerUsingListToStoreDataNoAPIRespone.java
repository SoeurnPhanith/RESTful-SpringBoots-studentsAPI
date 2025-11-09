package com.example.student_api.controllers;

import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.services.service_implement.StudentServiceUsingListToStoreDataNoAPIResponeImplement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping ("/mobileAppApiVersion2")
public class StudentsControllerUsingListToStoreDataNoAPIRespone {

    private final StudentServiceUsingListToStoreDataNoAPIResponeImplement studentServiceUsingListToStoreDataNoAPIResponeImplement;
    //Inject data from service implement
    @Autowired
    public StudentsControllerUsingListToStoreDataNoAPIRespone(StudentServiceUsingListToStoreDataNoAPIResponeImplement studentServiceUsingListToStoreDataNoAPIResponeImplement){
        this.studentServiceUsingListToStoreDataNoAPIResponeImplement =
                studentServiceUsingListToStoreDataNoAPIResponeImplement;
    }

    /*post data in to studentList*/
    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody StudentsEntityForList students){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.createStudent(students);
    }

    /*Get all students*/
    @GetMapping
    public ResponseEntity<List<StudentsEntityForList>> getAllStudent(){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.getAllStudent();
    }

    /*Get student by id*/
    @GetMapping ( "/{id}")
    public ResponseEntity<StudentsEntityForList> getStudentById(@PathVariable Integer id){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.getStudentById(id);
    }

    //Update student
    @PutMapping ("/{id}")
    public ResponseEntity<StudentsEntityForList> updateStudent(
            @PathVariable Integer id,
            @RequestBody StudentsEntityForList students
    ){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.updateStudent(students,id);
    }

    /*delete student by id*/
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOnlyOneStudent(@PathVariable Integer id){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.deleteStudentById(id);
    }

    /*Delete all student*/
    @DeleteMapping("/deleteAll")
    public ResponseEntity<String> deleteAllStudent(){
        return studentServiceUsingListToStoreDataNoAPIResponeImplement.deleteAllStudent();
    }

}
