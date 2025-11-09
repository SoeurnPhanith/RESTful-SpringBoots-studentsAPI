package com.example.student_api.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping (path = "/mobileAppApiVersion1")
public class StudentControllerTestRoute {
    @GetMapping
    public String show(){
        return "Hello, to java Spring in linux";
    }

    @GetMapping ("/message")
    public String message(){
        return "I want to be a mobile app developer";
    }

    @GetMapping(path = "/getAge")
    public String getAge(@RequestParam Integer age){
        return "I am : " + age + " years old";
    }
    //http://localhost:8080/mobileAppAPI/getAge?age=19
    //catching parameter

    @GetMapping("/{id}")
    public String getUserId(@PathVariable Integer id){
        return "This user id is : " + id;
    }
    //Using pathVariable to catch variable user input on route
    //http://localhost:8080/mobileAppAPI/10

//    @GetMapping("/{username}")
//    public String getAdminName(@PathVariable String username){
//        return "Welcome admin "+ username;
//    }
}
