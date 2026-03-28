package com.example.StudentManagement.service;

import com.example.StudentManagement.model.Student;
import com.example.StudentManagement.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepo repo;

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Student addStudent(Student student, MultipartFile profilePhoto) throws IOException {
        if(profilePhoto != null && !profilePhoto.isEmpty()){
            student.setImageName(profilePhoto.getOriginalFilename());
            student.setImageType(profilePhoto.getContentType());
            student.setProfilePhoto(profilePhoto.getBytes());
        }
        return repo.save(student);
    }


    public Student updateStudent(int id, Student student, MultipartFile profilePhoto) throws IOException {
        if(profilePhoto != null && !profilePhoto.isEmpty()){
            student.setImageName(profilePhoto.getOriginalFilename());
            student.setImageType(profilePhoto.getContentType());
            student.setProfilePhoto(profilePhoto.getBytes());
        }
        return repo.save(student);

    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public List<Student> searchStudents(String keyword) {
        return repo.searchStudents(keyword);
    }
}
