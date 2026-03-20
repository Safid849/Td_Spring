package com.spring.td.spring_next_td.controller;

import com.spring.td.spring_next_td.modele.Student;
import com.spring.td.spring_next_td.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> studentList) {
        studentService.addStudents(studentList);
        return studentService.getFormattedNames();
    }

    @GetMapping("/students")
    public ResponseEntity<String> getStudentsByFormat(
            @RequestHeader(name = "Accept", defaultValue = "text/plain") String acceptHeader) {

        if ("text/plain".equals(acceptHeader)) {
            return ResponseEntity.ok(studentService.getFormattedNames());
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_ACCEPTABLE)
                    .body("Format not supported");
        }
    }
}
