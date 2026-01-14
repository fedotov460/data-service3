package ru.rksp.data_service3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.rksp.data_service3.dto.StudentCreateRequest;
import ru.rksp.data_service3.dto.StudentResponse;
import ru.rksp.data_service3.entity.Student;
import ru.rksp.data_service3.repository.StudentRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repo;

    @PostMapping
    public ResponseEntity<StudentResponse> create(@Valid @RequestBody StudentCreateRequest request) {
        Student s = new Student();
        s.setFullName(request.getFullName());
        s.setPassport(request.getPassport());

        Student saved = repo.save(s);

        StudentResponse resp = toResponse(saved);
        return ResponseEntity.status(201).body(resp);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>> list() {
        return ResponseEntity.ok(
                repo.findAll().stream().map(this::toResponse).toList()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getById(@PathVariable Long id) {
        Student st = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        return ResponseEntity.ok(toResponse(st));
    }

    private StudentResponse toResponse(Student s) {
        StudentResponse r = new StudentResponse();
        r.setId(s.getId());
        r.setFullName(s.getFullName());
        r.setPassport(s.getPassport());
        return r;
    }
}