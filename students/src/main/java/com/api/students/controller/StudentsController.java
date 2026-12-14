package com.api.students.controller;


import com.api.students.model.Students;
import com.api.students.service.StudentsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;

@RestController
@RequestMapping("students/")
@CrossOrigin(origins = "*")
public class StudentsController {

    private StudentsService studentsService;

    public StudentsController(StudentsService studentsService){
        this.studentsService = studentsService;
    }

    @PostMapping("addStudent/")
    public Students newStudent(@RequestBody Students studentsObject){
        return studentsService.newStudent(studentsObject);
    }


    @PostMapping("addStudents/")
    public List<Students>  newStudents(@RequestBody List<Students> studentsObjects){
        return studentsService.newStudents(studentsObjects);
    }


    @GetMapping("getStudents/")
    public List<Students> allStudents() {
        return studentsService.allStudents();
    }

    @GetMapping("student/{id}")
    public ResponseEntity<?> getStudent(@PathVariable int id){
        Students student = studentsService.getStudent(id);
        return new ResponseEntity<>(student, HttpStatus.FOUND);
    }


    @DeleteMapping("delStudent/{id}")
    public String delStudent(@PathVariable int id){
        return studentsService.delStudent(id);
    }


}
