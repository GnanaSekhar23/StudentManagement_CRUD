package com.example.StudentManagement.controller;

import com.example.StudentManagement.model.Student;
import com.example.StudentManagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents(){
        return new ResponseEntity<>(service.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id) {
        Student student = service.getStudentById(id);

        if(student != null){
            return new ResponseEntity<>(student, HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/student")
    public ResponseEntity<?> addStudent(@RequestPart Student student,
                                        @RequestPart(required = false)MultipartFile profilePhoto){
        try{
            Student saved = service.addStudent(student, profilePhoto);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/student/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable int id,
                                           @RequestPart Student student,
                                           @RequestPart(required = false) MultipartFile profilePhoto){
        try{
            Student updatedStudent = service.updateStudent(id, student, profilePhoto);
            if(updatedStudent != null)
                return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
            else
                return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        } catch (IOException e){
            return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
        Student student = service.getStudentById(id);
        if(student != null){
            service.deleteStudent(id);
            return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Student not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/student/{id}/photo")
    public ResponseEntity<byte[]> getStudentPhoto(@PathVariable int id){
        Student student = service.getStudentById(id);
        if(student == null || student.getProfilePhoto() == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(student.getImageType()))
                .body(student.getProfilePhoto());

    }

    @GetMapping("/students/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam String keyword){
        return new ResponseEntity<>(service.searchStudents(keyword), HttpStatus.OK);
    }




}
