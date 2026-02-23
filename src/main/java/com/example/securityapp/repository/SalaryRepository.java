package com.example.securityapp.repository;

import com.example.securityapp.entity.Salary;
import com.example.securityapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalaryRepository extends JpaRepository<Salary, Long> {
    Optional<Salary> findByUser(User user);
}