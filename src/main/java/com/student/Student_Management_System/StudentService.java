package com.student.Student_Management_System;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student addStudent(Student s){
        return repo.save(s);
    }

    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    public Student getStudentById(String id) {
        return repo.findById(id).orElse(null);
    }

    public String deleteStudent(String id ) {
        repo.deleteById(id);
        return "Student Deleted"  ;
    }

    public Student updateStudent(String id, Student newStudent) {
        return repo.findById(id).map(old -> {
            old.setName(newStudent.getName());
            old.setBranch(newStudent.getBranch());
            return repo.save(old);
        }).orElse(null);
    }
}
