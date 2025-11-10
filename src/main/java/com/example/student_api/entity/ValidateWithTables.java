package com.example.student_api.entity;
//All Validation of this need to add a dependencies name validate
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "tbl_students")
public class ValidateWithTables {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Integer id;

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 100, message = "Full name must be between 3 and 100 characters")
    @Column(name = "full_name", nullable = false)
    private String name;

    @NotEmpty(message = "......")
    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "Male|Female", message = "Gender must be Male or Female only")
    @Column(nullable = false)
    private String gender;

    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 60, message = "Age must be less than 60")
    @Column(nullable = false)
    private Integer age;

    @NotNull(message = "GPA is required")
    @DecimalMin(value = "0.0", message = "GPA must be >= 0.00")
    @DecimalMax(value = "4.00", message = "GPA must be <= 4.00")
    @Column(nullable = false)
    private Double gpa;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 200, message = "Address must be between 5 and 200 characters")
    @Column(nullable = false)
    private String address;

    // 🟢 Default Constructor (Hibernate requires this)
    public ValidateWithTables() {}

    // 🟢 All-Args Constructor (optional, for testing or service usage)
    public ValidateWithTables(String name, String gender, Integer age, Double gpa, String address) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.gpa = gpa;
        this.address = address;
    }

    // 🟢 Getters and Setters (Required)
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
