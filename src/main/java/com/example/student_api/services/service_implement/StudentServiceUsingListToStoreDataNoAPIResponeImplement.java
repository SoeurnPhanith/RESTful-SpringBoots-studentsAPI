package com.example.student_api.services.service_implement;

import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.services.StudentServiceUsingListToStoreDataNoAPIRespone;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceUsingListToStoreDataNoAPIResponeImplement implements StudentServiceUsingListToStoreDataNoAPIRespone {

    /* Create list to Store data with user */
    ArrayList<StudentsEntityForList> studentsList = new ArrayList<StudentsEntityForList>();

    //post data
    @Override
    public ResponseEntity<String> createStudent(StudentsEntityForList students) {
        /*Check student who already have in list with id ,name,age*/
        boolean isExist = studentsList.stream()
                .anyMatch(stu ->
                        stu.getId().equals(students.getId()) &&
                                stu.getName().equalsIgnoreCase(students.getName()) &&
                                stu.getAge().equals(students.getAge())
                );
        if(isExist){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("This student is already Exits");
        }

        /*Check age if age is after 17y can study in university*/
        if(students.getAge() < 18){
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body("This student is too young can not accept");
        }

        /*Add to list if it not exits and age after 17year old*/
        studentsList.add(students);
        return ResponseEntity.status(HttpStatus.CREATED).body("Add student success");
    }

    //getAllStudent
    @Override
    public ResponseEntity<List<StudentsEntityForList>> getAllStudent() {
        if(studentsList.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            //build() is a method to specific of ResponEntity
        }
        return ResponseEntity.ok(studentsList);
    }

    //get studentById
    @Override
    public ResponseEntity<StudentsEntityForList> getStudentById(Integer id) {
        for (StudentsEntityForList student : studentsList) {
            if (student.getId().equals(id)) {
                return ResponseEntity.status(HttpStatus.OK).body(student);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    //update student
    @Override
    public ResponseEntity<StudentsEntityForList> updateStudent(StudentsEntityForList student, Integer id) {
        //get all data and check student by id
        for(int i=0; i<studentsList.size();i++){
            StudentsEntityForList update = studentsList.get(i);
            if(update.getId().equals(id)){
                update.setName(student.getName());
                update.setGender(student.getGender());
                update.setAge(student.getAge());
                update.setGPA(student.getGPA());
                update.setAddress(student.getAddress());

                //save student before update
                studentsList.set(i, update);
                return ResponseEntity.status(HttpStatus.OK).body(update);
            }
        }

        //can't find any student to update
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    //delete student by ID
    @Override
    public ResponseEntity<String> deleteStudentById(Integer id) {
        //get all student and find it
        for(int i=0; i<studentsList.size(); i++){
            StudentsEntityForList deleteStudents = studentsList.get(i);
            if(deleteStudents.getId().equals(id)){
                studentsList.remove(i);
                return ResponseEntity.status(HttpStatus.OK).body("Delete student success");
            }
        }

        //don't see student to delete
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not found this student id");
    }

    //delete All Student
    @Override
    public ResponseEntity<String> deleteAllStudent() {
        if (studentsList.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("Student list is already empty.");
        }
        studentsList.clear();
        return ResponseEntity.status(HttpStatus.OK)
                .body("All students have been deleted successfully.");
    }
}
