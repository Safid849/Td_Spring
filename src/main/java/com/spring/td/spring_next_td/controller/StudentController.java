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
