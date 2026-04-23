package com.ltc.codepolislearningrediscaching.controller;

import com.ltc.codepolislearningrediscaching.dto.request.StudentRequestDto;
import com.ltc.codepolislearningrediscaching.dto.response.StudentResponseDto;
import com.ltc.codepolislearningrediscaching.repo.StudentRepository;
import com.ltc.codepolislearningrediscaching.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/students")
public class StudentController {

    private final StudentService  studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    @PostMapping("/create")
    public ResponseEntity<StudentResponseDto> post(@RequestBody StudentRequestDto studentRequestDto) {
        StudentResponseDto st = studentService.create(studentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(st);

    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getById(@PathVariable Long id) {
        StudentResponseDto st = studentService.getById(id);

        return ResponseEntity.ok(st);

    }

    @GetMapping("/getAll")
    public ResponseEntity<List<StudentResponseDto>> getAll() {
        List<StudentResponseDto> st = studentService.getAll();
        return ResponseEntity.ok(st);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id ){
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
