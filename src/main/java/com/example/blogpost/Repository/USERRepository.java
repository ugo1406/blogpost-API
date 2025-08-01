package com.example.blogpost.Repository;

import com.example.blogpost.model.USER;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface USERRepository extends JpaRepository<USER, String> {
    Optional<USER>  findByEmail(String email);
}
