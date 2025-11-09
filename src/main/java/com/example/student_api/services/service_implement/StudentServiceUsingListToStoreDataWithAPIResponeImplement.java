package com.example.student_api.services.service_implement;

import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.services.StudentServiceUsingListToStoreDataWithAPIRespone;
import com.example.student_api.utils.ApiRespone;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceUsingListToStoreDataWithAPIResponeImplement implements StudentServiceUsingListToStoreDataWithAPIRespone {

    //List to Store Data
    ArrayList<StudentsEntityForList> studentList = new ArrayList<>();

    //Post data
    @Override
    public ResponseEntity<ApiRespone<StudentsEntityForList>> createStudent(StudentsEntityForList students) {
        //Check IF have already student is don't accept them to insert or post data
        boolean studentExist = studentList.stream().anyMatch(
                stu ->
                        stu.getId().equals(students.getId()) &&
                        stu.getName().equalsIgnoreCase(students.getName()) &&
                        stu.getAge().equals(students.getAge())
        );
        if(studentExist){
            return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(
                    new ApiRespone<>(
                            false,
                            "This student is already Exits",
                            null
                    )
            );
        }

        //check student age
        if(students.getAge() < 18){
            return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(
              new ApiRespone<>(
                      false,
                      "This student is too young try again!",
                      null
              )
            );
        }

        //add student to list
        studentList.add(students);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiRespone<>(
                        true,
                        "create this student success",
                        students
                )
        );
    }

    //Get all student
    @Override
    public ResponseEntity<ApiRespone<List<StudentsEntityForList>>> getAllStudent() {
        //check empty data or not
        if(studentList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "No data record in list",
                            null
                    )
            );
        }

        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiRespone<>(
                        true,
                        "here is all student in list",
                        studentList
                )
        );
    }

    //get only one student by id
    @Override
    public ResponseEntity<ApiRespone<StudentsEntityForList>> getStudentById(Integer id) {
        //check empty data or not
        if(studentList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "No data record in list",
                            null
                    )
            );
        }

        //get all data
        for(StudentsEntityForList student : studentList){
            if(student.getId().equals(id)){
                return ResponseEntity.status(HttpStatus.OK).body(
                        new ApiRespone<>(
                                true,
                                "get student success",
                                student
                        )
                );
            }
        }

        //if not found
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiRespone<>(
                        false,
                        "This student id " + id + " id not found",
                        null
                )
        );
    }

    //update student only one
    @Override
    public ResponseEntity<ApiRespone<StudentsEntityForList>> updateStudent(StudentsEntityForList students, Integer id) {
        if(studentList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "No student for update",
                            null
                    )
            );
        }

        //get all student and check it
        for(int i=0; i<studentList.size(); i++){
            StudentsEntityForList updateStudent = studentList.get(i);
            if(updateStudent.getId().equals(id)){
                //update it
                updateStudent.setName(students.getName());
                updateStudent.setGender(students.getGender());
                updateStudent.setAge(students.getAge());
                updateStudent.setGPA(students.getGPA());
                updateStudent.setAddress(students.getAddress());

                //save it again in list
                studentList.set(i, updateStudent);
                return ResponseEntity.status(HttpStatus.OK).body(
                        new ApiRespone<>(
                                true,
                                "update this student id " + id + " successfully",
                                updateStudent
                        )
                );
            }
        }

        //find student id not found
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiRespone<>(
                        false,
                        "This student id is not found",
                        null
                )
        );
    }

    //delete student but only one student
    @Override
    public ResponseEntity<ApiRespone<String>> deleteStudentById(Integer id) {
       if(studentList.isEmpty()){
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                   new ApiRespone<>(
                           false,
                           "No data in list to update",
                           null
                   )
           );
       }

       //get all student and check it
       for(int i=0; i<studentList.size(); i++){
           StudentsEntityForList existStudent = studentList.get(i);
           if(existStudent.getId().equals(id)){
               studentList.remove(i);
               return ResponseEntity.status(HttpStatus.OK).body(
                       new ApiRespone<>(
                               true,
                               "delete student has id " + id + "already!",
                               "Success"
                       )
               );
           }
       }

       //if not found this student id
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ApiRespone<>(
                        false,
                        "id "+ id + " is not in list",
                        "Not found"
                )
        );
    }

    @Override
    public ResponseEntity<ApiRespone<String>> deleteAllStudent() {
        if(studentList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "No data in list to update",
                            null
                    )
            );
        }

        //remove all student in list
        studentList.clear();
        return ResponseEntity.ok(
                new ApiRespone<>(
                        true,
                        "delete already!",
                        "Delete student successfully"
                )
        );
    }
}
