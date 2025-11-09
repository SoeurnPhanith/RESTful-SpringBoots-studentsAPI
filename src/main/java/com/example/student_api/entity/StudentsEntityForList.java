package com.example.student_api.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StudentsEntityForList {

    private Integer id;

    @JsonProperty("fullname")
    private String name;

    private String gender;

    private Integer age;

    private Double gpa;

    private String address;

    public StudentsEntityForList() {}

    public StudentsEntityForList(Integer id, String name, String gender, Integer age, Double gpa, String address) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.gpa = gpa;
        this.address = address;
    }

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

    public Double getGPA() {
        return gpa;
    }

    public void setGPA(Double gpa) {
        this.gpa = gpa;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
