package com.example.securityapp.controller;

import com.example.securityapp.entity.*;
import com.example.securityapp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/salary")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryRepository salaryRepository;
    private final UserRepository userRepository;

    @GetMapping
    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    @GetMapping("/user/{userId}")
    public Salary getUserSalary(@PathVariable Long userId) {
        User user = userRepository.findById(userId).orElseThrow();
        return salaryRepository.findByUser(user).orElseThrow();
    }

    @PostMapping("/{userId}")
    public Salary createSalary(
            @PathVariable Long userId,
            @RequestBody Salary salary) {

        User user = userRepository.findById(userId).orElseThrow();
        salary.setUser(user);

        return salaryRepository.save(salary);
    }
}