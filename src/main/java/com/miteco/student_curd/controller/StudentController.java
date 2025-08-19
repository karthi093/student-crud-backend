package com.miteco.student_curd.controller;

import com.miteco.student_curd.model.Student;
import com.miteco.student_curd.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @GetMapping
    public List<Student> getAll(){
        return repository.findAll();
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return repository.save(student);
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return repository.findById(id).orElse(null);
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        student.setId(id);
        return repository.save(student);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        repository.deleteById(id);
    }

}
