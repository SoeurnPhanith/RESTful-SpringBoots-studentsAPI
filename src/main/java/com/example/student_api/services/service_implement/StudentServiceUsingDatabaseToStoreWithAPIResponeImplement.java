package com.example.student_api.services.service_implement;

import com.example.student_api.entity.StudentsEntityForDatabase;
import com.example.student_api.entity.StudentsEntityForList;
import com.example.student_api.repository.StudentsRepository;
import com.example.student_api.services.StudentServiceUsingDatabaseToStoreWithAPIRespone;
import com.example.student_api.utils.ApiRespone;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceUsingDatabaseToStoreWithAPIResponeImplement implements StudentServiceUsingDatabaseToStoreWithAPIRespone {

    //Inject data from repository
    private final StudentsRepository studentsRepository;

    @Autowired
    public StudentServiceUsingDatabaseToStoreWithAPIResponeImplement(StudentsRepository studentsRepository) {
        this.studentsRepository = studentsRepository;
    }

    //post data in to database
    @Override
    public ResponseEntity<ApiRespone<StudentsEntityForDatabase>> createStudent(StudentsEntityForDatabase students) {
      try{
          //check it already have or not
          boolean existsStudents = studentsRepository.existsByNameAndAgeAndGpa(
                  students.getName(), students.getAge(), students.getGpa()
          );
          if(existsStudents){
              return ResponseEntity.status(HttpStatus.CONFLICT).body(
                      new ApiRespone<>(
                            false,
                            "This student is already exits",
                            null
                      )
              );
          }

          //check validate empty field name or not
          if(students.getName() == null|| students.getName().trim().isEmpty()){
              return ResponseEntity.badRequest().body(
                      new ApiRespone<>(
                              false,
                              "Student name is required",
                              null
                      )
              );
          }

          //check validate field gender empty or not
          if(students.getGender() == null || students.getGender().trim().isEmpty()){
              return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                      new ApiRespone<>(
                              false,
                              "Student name is required",
                              null
                      )
              );
          }

          // Validate gender if wrong of male and female not accept
          if (
              !students.getGender().equalsIgnoreCase("Male") &&
              !students.getGender().equalsIgnoreCase("Female")
          ) {
              return ResponseEntity.badRequest().body(
                      new ApiRespone<>(
                              false,
                              "Gender must be either Male or Female",
                              null
                      )
              );
          }

          //check student young or no
          if(students.getAge() < 18 || students.getAge()>55){
              return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                      new ApiRespone<>(
                              false,
                              "This student age is too young! or old can accept to study",
                              null
                      )
              );
          }

          //check validation of GPA
          if(students.getGpa() <0.0 || students.getGpa()>4.0){
              return ResponseEntity.badRequest().body(
                      new ApiRespone<>(
                              false,
                              "GPA must be between 0.0 and 4.0",
                              null
                      )
              );
          }

          //save student into database
          StudentsEntityForDatabase addStudent = studentsRepository.save(students);
          return ResponseEntity.ok(
                  new ApiRespone<>(
                        true,
                        "add student success",
                        addStudent
                  )
          );
      }catch (Exception exception){
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                  new ApiRespone<>(
                          false,
                          "Error : " + exception.getMessage(),
                          null
                  )
          );
      }
    }

    @Override
    public ResponseEntity<ApiRespone<List<StudentsEntityForDatabase>>> getAllStudent() {
        try {
            List<StudentsEntityForDatabase> getAll = studentsRepository.findAll();

            //check it having in database or not
            if(getAll.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                        new ApiRespone<>(
                                false,
                                "No data record in database",
                                null
                        )
                );
            }

            //get and show data from database
            return ResponseEntity.ok(
                    new ApiRespone<>(
                            true,
                            "get all student successfully",
                            getAll
                    )
            );
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    new ApiRespone<>(
                            false,
                            exception.getMessage(),
                            null
                    )
            );
        }
    }

    @Override
    public ResponseEntity<ApiRespone<Optional<StudentsEntityForDatabase>>> getStudentById(Integer id) {
        try{
            //check student who get have or not
            Optional<StudentsEntityForDatabase> getStudentById = studentsRepository.findById(id);
            //optional Type is store findById() and isPresent()
            if(getStudentById.isPresent()){
                return ResponseEntity.ok().body(
                        new ApiRespone<>(
                                true,
                                "get student id " + id + " successful",
                                getStudentById
                        )
                );
            }

            //not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "Not found the student who have id "+ id,
                            null
                    )
            );
        } catch (Exception exception){
            return ResponseEntity.internalServerError().body(
                    new ApiRespone<>(
                            false,
                            exception.getMessage(),
                            null
                    )
            );
        }
    }

    @Override
    public ResponseEntity<ApiRespone<StudentsEntityForDatabase>> updateStudent(Integer id, StudentsEntityForDatabase students) {
        try{
            //Check student by id having or not to update
            Optional<StudentsEntityForDatabase> findStudent = studentsRepository.findById(id);
            if(findStudent.isPresent()){
                //get data and update it
                StudentsEntityForDatabase updateStudent = findStudent.get();

                updateStudent.setName(students.getName());
                updateStudent.setGender(students.getGender());
                updateStudent.setAge(students.getAge());
                updateStudent.setGpa(students.getGpa());
                updateStudent.setAddress(students.getAddress());

                //save it
                studentsRepository.save(updateStudent);
                return ResponseEntity.ok().body(
                        new ApiRespone<>(
                                true,
                                "update student having id " + id + " successfully",
                                updateStudent
                        )
                );
            }

            //check not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "student having id " + id + " not found so can't be update!",
                            null
                    )
            );

        } catch (Exception e) {
           return ResponseEntity.internalServerError().body(
                   new ApiRespone<>(
                           false,
                           e.getMessage(),
                           null
                   )
           );
        }
    }

    @Override
    public ResponseEntity<ApiRespone<String>> deleteStudentById(Integer id) {
        try{
            //Find student and remove by Id
            Optional<StudentsEntityForDatabase> removeStudent = studentsRepository.findById(id);
            if(removeStudent.isPresent()){
                studentsRepository.deleteById(id);
                return ResponseEntity.ok().body(
                        new ApiRespone<>(
                                true,
                                "Delete student having id " + id + " successfully",
                                "Done"
                        )
                );
            }

            //if not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new ApiRespone<>(
                            false,
                            "can't not find this student id",
                            "Not found"
                    )
            );
        }catch (Exception exception){
            return ResponseEntity.internalServerError().body(
                    new ApiRespone<>(
                            false,
                            exception.getMessage(),
                            null
                    )
            );
        }
    }

    @Override
    public ResponseEntity<ApiRespone<String>> deleteAllStudent() {
       try{
            studentsRepository.deleteAll();
            return ResponseEntity.ok().body(
                    new ApiRespone<>(
                            true,
                            "delete all student Success",
                            "Done!"
                    )
            );
       }catch (Exception exception){
           return ResponseEntity.internalServerError().body(
                   new ApiRespone<>(
                           false,
                           exception.getMessage(),
                           null
                   )
           );
       }
    }
}
