package com.demo.student_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentContoller {

    @Autowired
    StudentRepo studentRepo;

    @GetMapping("/getAllStudents")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @GetMapping("/addStudent")
    public String addStudent(Student student) {
        Student newStudent = new Student();
        newStudent.setName("NEW GUY");
        newStudent.setAge(1);
        studentRepo.save(newStudent);
        return "Saved : " + newStudent.toString();
    }
    @GetMapping("/getStudents")
    public List<Student> getStudents() {
        return List.of(
                new Student("John Doe", 1, 21),
                new Student("Jane Smith", 2, 22),
                new Student("Alice Johnson", 3, 18)
        );
    }

    @GetMapping("/")
    public String welcome() {
        return "Welcome to the Student Application!";
    }

}
