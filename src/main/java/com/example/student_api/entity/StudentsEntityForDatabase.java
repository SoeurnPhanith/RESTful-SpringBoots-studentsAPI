package com.example.student_api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "tbl_students")
public class StudentsEntityForDatabase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Integer id;

    @JsonProperty("full_name") // map JSON field -> Java field
    @Column(name = "fullname", nullable = false)
    private String name;

    @Column(nullable = false)
    private String gender;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private Double gpa;

    @Column(nullable = false)
    private String address;

    // 🔹 Default constructor
    public StudentsEntityForDatabase() {}

    // 🔹 All-args constructor
    public StudentsEntityForDatabase(Integer id, String name, String gender, Integer age, Double gpa, String address) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.gpa = gpa;
        this.address = address;
    }

    // 🔹 Getters & Setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }

    public Double getGpa() {
        return gpa;
    }
    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
}
