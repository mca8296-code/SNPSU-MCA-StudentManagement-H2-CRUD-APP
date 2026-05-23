package com.snpsu.StudentManagementCRUD;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo = repo;

    }
    public List<Student> getAll(){
        return repo.findAll(); // same as -> Select *from student
    }
    //Fetch a student by his/her id
    public Student getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    //This method will save the student into database
    public void save(Student student){
        repo.save(student);
    }
    //This method will delete a student based on his/her id
    public void delete(Long id){
        repo.deleteById(id);
    }
}
