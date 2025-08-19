package com.miteco.student_curd.repository;

import com.miteco.student_curd.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
