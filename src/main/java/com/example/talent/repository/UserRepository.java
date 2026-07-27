package com.example.talent.repository;

import com.example.talent.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository <User, Long> {

    public Boolean existsByEmail(String Email);
}
