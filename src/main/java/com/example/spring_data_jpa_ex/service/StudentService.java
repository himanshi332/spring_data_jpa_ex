//package com.example.spring_data_jpa_ex.service;
//
//import com.example.spring_data_jpa_ex.model.Student;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class StudentService {
//    private StudentRepo repo;
//    public StudentRepo getRepo(){
//        return repo;
//
//    }
//    @Autowired
//    public void setRepo(StudentRepo repo){
//        this.repo=repo;
//    }
//    public void addStudent(Student s){
//        repo.save(s);
//    }
//    public List<Student> getStudents(){
//        return repo.findAll();
//    }
//
//
//}
