package com.priyanshi.jpaCRUD.controller;

import com.priyanshi.jpaCRUD.entity.Student;
import com.priyanshi.jpaCRUD.service.ServiceImpl;
import com.priyanshi.jpaCRUD.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
@RequestMapping("/student")
@RestController
public class StudentController {


    @Autowired
    StudentService studentservice;

    @PostMapping("/add")
    public boolean addStudent(@RequestBody Student student){
        boolean status=studentservice.addStudent(student);
        return status;
    }

    @GetMapping
    public Page<Student> getAllStudents(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size){
        return studentservice.getAllStudents(page,size);
    }

    @GetMapping("/get/{id}")
    public Student getStudentById(@PathVariable Long id){
        Student student=studentservice.getStudentById(id);
        return student;
    }

    @PutMapping("update/{id}")
    public  String updateStudent(@PathVariable Long id ,@RequestBody Student student){
        return studentservice.updateStudent(id, student);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable Long id){
        return studentservice.deleteStudentById(id);
    }

}
