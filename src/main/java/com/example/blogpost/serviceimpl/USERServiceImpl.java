package com.example.blogpost.serviceimpl;

import com.example.blogpost.Repository.USERRepository;
import com.example.blogpost.dto.LoginDto;
import com.example.blogpost.exception.UserDoesNotExistException;
import com.example.blogpost.model.USER;
import com.example.blogpost.service.USERService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class USERServiceImpl implements USERService {
    @Autowired
    private USERRepository userRepository;



    @Override
    public USER createRegister(USER user) {
        USER user2 = new USER();

        user2.setUsername(user.getUsername());
        user2.setPassword(user.getPassword());
        user2.setEmail(user.getEmail());

        userRepository.save(user2);
        return user2;
    }

    @Override
    public String loginUser(LoginDto user) {
       Optional<USER> user1 = Optional.ofNullable(userRepository.findByEmail(user.getEmail()))
               .orElseThrow(()-> new UserDoesNotExistException("USER DOES NOT EXIST"));
        if (!user1.get().getPassword().equals(user.getPassword())){
            throw new RuntimeException("PASSWORD DOES NOT MATCH");
        }
    return "SUCCESS";}


}


