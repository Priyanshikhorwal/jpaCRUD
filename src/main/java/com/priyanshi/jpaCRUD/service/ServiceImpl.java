package com.priyanshi.jpaCRUD.service;

import com.priyanshi.jpaCRUD.entity.Student;
import com.priyanshi.jpaCRUD.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServiceImpl implements StudentService{

    @Autowired
    StudentRepository studentRepository;

    @Override
    public boolean addStudent(Student stu) {
        boolean status=false;

        try{
            studentRepository.save(stu);
            status=true;
        }
        catch(Exception e){
            e.printStackTrace();

            status=false;
        }

        return status;
    }

    @Override
    public String updateStudent(Long id, Student stu) {
        Optional<Student> optional = studentRepository.findById(id);

        if (optional.isPresent()) {

            Student student = optional.get();

            student.setName(stu.getName());
            student.setContact_no(stu.getContact_no());
            student.setEmail(stu.getEmail());
            student.setCgpa(stu.getCgpa());

            studentRepository.save(student);

            return "User updated";
        }
        return "User not found";
    }

    @Override
    public Student getStudentById( Long id){
        Optional<Student> student=studentRepository.findById(id);
        return student.orElse(null);
    }

    @Override
    public String deleteStudentById( Long id){
        studentRepository.deleteById(id);
        return "user deleted ";
    }

    @Override
    public Page<Student> getAllStudents(int page, int size){
        Pageable pageable= PageRequest.of(page,size);
        return studentRepository.findAll(pageable);
    }

}
