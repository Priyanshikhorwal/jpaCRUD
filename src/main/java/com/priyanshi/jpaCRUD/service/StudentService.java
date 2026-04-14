package com.priyanshi.jpaCRUD.service;

import com.priyanshi.jpaCRUD.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


public interface StudentService {

    public boolean addStudent(Student stu);

    public Student getStudentById( Long id);

    public String updateStudent(Long id, Student stu);

    String deleteStudentById(Long id);

    Page<Student> getAllStudents(int page, int size);
}
