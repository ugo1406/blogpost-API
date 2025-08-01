package com.example.blogpost.Controller;

import com.example.blogpost.dto.LoginDto;
import com.example.blogpost.model.USER;
import com.example.blogpost.service.USERService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class USERController {

    @Autowired
    private USERService userService;

    @PostMapping("/adduser")
    public USER createRegister(@RequestBody USER user) {
        userService.createRegister(user);
        return user;
}
    @PostMapping("/login")
    public String loginDto(@RequestBody LoginDto user){
        userService.loginUser(user);
         return"success";
    }}
