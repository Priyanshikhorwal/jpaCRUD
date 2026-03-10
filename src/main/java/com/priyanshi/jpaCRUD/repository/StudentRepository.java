package com.priyanshi.jpaCRUD.repository;

import com.priyanshi.jpaCRUD.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
