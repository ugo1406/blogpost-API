package com.example.blogpost.service;

import com.example.blogpost.dto.LoginDto;
import com.example.blogpost.model.USER;
import org.springframework.stereotype.Service;

import java.util.List;


public interface USERService {

    USER createRegister(USER user);
//    String loginDto(USER user);


//    String loginUser(USER user);

    String loginUser(LoginDto user);
}
