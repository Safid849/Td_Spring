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
    public ResponseEntity<String> welcome(@RequestParam(name = "name", required = false) String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Le paramètre 'name' est obligatoire.");
        }
        return ResponseEntity
                .ok("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudents(@RequestBody List<Student> studentList) {
        try {
            studentService.addStudents(studentList);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(studentService.getAll());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors du traitement : " + e.getMessage());
        }
    }



    @GetMapping("/students")
    public ResponseEntity<?> getStudents(
            @RequestHeader(name = "Accept", defaultValue = "text/plain") String acceptHeader) {
            try {
                if (acceptHeader == null || acceptHeader.isBlank()) {
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
                }

                if (!(acceptHeader.equals("text/plain") && !acceptHeader.equals("application/json"))) {
                    return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                            .body("Format not supported");
                }

                return ResponseEntity.ok(studentService.getAll());
            }
            catch (Exception e){
                return ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }
    }
}
