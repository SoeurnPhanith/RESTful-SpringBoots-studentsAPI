package com.example.student_api.repository;

import com.example.student_api.entity.StudentsEntityForDatabase;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentsRepository extends JpaRepository<StudentsEntityForDatabase, Integer > {
    //manange of crud in database
    //save, remove, find, findById....


    //more customize about function to use
    boolean existsByNameAndAgeAndGpa(String name, Integer age, Double gpa);

}
