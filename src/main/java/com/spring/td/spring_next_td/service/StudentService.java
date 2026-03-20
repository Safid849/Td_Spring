package com.spring.td.spring_next_td.service;

import com.spring.td.spring_next_td.modele.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();

    public void addStudents(List<Student> newStudents) {
        students.addAll(newStudents);
    }

    public List<Student> getAll() {
        return students;
    }

    public String getFormattedNames() {
        return students.stream()
                .map(s -> s.firstName() + " " + s.lastName())
                .collect(Collectors.joining(", "));
    }
}
