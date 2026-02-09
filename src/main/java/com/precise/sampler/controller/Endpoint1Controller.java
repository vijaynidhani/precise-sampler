package com.precise.sampler.controller;

import com.precise.sampler.model.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Endpoint1Controller {

    @GetMapping("/endpoint1")
    public ResponseEntity<Employee> endpoint1(
            @RequestParam(required = false) String id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(new Employee(id, name+name, department, email));
    }
}
