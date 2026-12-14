package com.api.students.service;

import com.api.students.model.Students;
import com.api.students.repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentsService {

    private StudentRepo studentRepo;

    public StudentsService(StudentRepo studentRepo){
        this.studentRepo = studentRepo;
    }

//    Saves 1 student in the model
    public Students newStudent(Students studentsObject){
        return studentRepo.save(studentsObject);
    }

//    Saves multiple students in the model at once
    public List<Students>  newStudents(List<Students> studentsObjects){
        return studentRepo.saveAll(studentsObjects);
    }

//  Display all students in the model
    public List<Students> allStudents() {
        return studentRepo.findAll();
    }

//    Gets a particular student by its id
    public Students getStudent(int id){
        return studentRepo.findById(id).get();
    }

//    Delete a particular student
    public String delStudent(int id){
        studentRepo.deleteById(id);
        return "The student has been deleted.";
    }


}
