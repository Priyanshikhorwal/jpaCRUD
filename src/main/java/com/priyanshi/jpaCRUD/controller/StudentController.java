package com.priyanshi.jpaCRUD.controller;

import com.priyanshi.jpaCRUD.entity.Student;
import com.priyanshi.jpaCRUD.service.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    ServiceImpl serviceimpl;

    @PostMapping("/add")
    public boolean addStudent(@RequestBody Student student){
        boolean status=serviceimpl.addStudent(student);
        return status;
    }
    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable Long id){
        Student student=serviceimpl.getStudentById(id);
        return student;
    }

}
