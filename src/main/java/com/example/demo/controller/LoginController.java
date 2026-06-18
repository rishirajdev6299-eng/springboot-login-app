package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Login;
import com.example.demo.repository.LoginRepository;

@RestController
@CrossOrigin(origins = "http://localhost:4200")

@RequestMapping("/api")

public class LoginController {

    @Autowired
    LoginRepository repo;

    @PostMapping("/login")

    public Object login(
            @RequestBody Login login){

        Login user =
                repo.findByUsernameAndPassword(

                        login.getUsername(),

                        login.getPassword()

                );

        if(user != null){

            return user;

        }

        else{

            return "Invalid Username or Password";

        }

    }

}