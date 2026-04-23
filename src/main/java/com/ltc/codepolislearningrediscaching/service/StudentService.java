package com.ltc.codepolislearningrediscaching.service;

import com.ltc.codepolislearningrediscaching.dto.request.StudentRequestDto;
import com.ltc.codepolislearningrediscaching.dto.response.StudentResponseDto;
import com.ltc.codepolislearningrediscaching.model.StudentEntity;
import com.ltc.codepolislearningrediscaching.repo.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private final String CACHE_NAME = "student";



    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public StudentResponseDto create(StudentRequestDto studentRequestDto) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(studentRequestDto.getName());
        studentEntity.setScore(studentRequestDto.getScore());

        StudentEntity savedStudent = studentRepository.save(studentEntity);

        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(savedStudent.getId());
        studentResponseDto.setName(savedStudent.getName());
        studentResponseDto.setScore(savedStudent.getScore());
        log.info("Create student successfully {}", studentResponseDto);

        return studentResponseDto;
    }

    @Cacheable(value = CACHE_NAME , key = "#id")
    public StudentResponseDto getById(Long id) {
        StudentEntity savedStudent = studentRepository.findById(id).orElse(null);
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(savedStudent.getId());
        studentResponseDto.setName(savedStudent.getName());
        studentResponseDto.setScore(savedStudent.getScore());
        System.out.println("Get student successfully");
        return studentResponseDto;
    }

    @Cacheable(value = CACHE_NAME + "_all")
    public List<StudentResponseDto> getAll() {
        return studentRepository.findAll().stream()
                .map(st -> {
                    StudentResponseDto studentResponseDto = new StudentResponseDto();
                    studentResponseDto.setId(st.getId());
                    studentResponseDto.setName(st.getName());
                    studentResponseDto.setScore(st.getScore());
                    return studentResponseDto;
                }).toList();
    }



    @CachePut(value = CACHE_NAME,key = "#id" )
    public StudentResponseDto update(Long id , StudentRequestDto studentRequestDto) {
        StudentEntity savedStudent = studentRepository.findById(id).orElse(null);
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setId(savedStudent.getId());
        studentResponseDto.setName(studentRequestDto.getName());
        studentResponseDto.setScore(studentRequestDto.getScore());
        return studentResponseDto;
    }

    @CacheEvict(value = CACHE_NAME, allEntries = true, key = "#id")
    public void deleteById(Long id) {
        studentRepository.deleteById(id);
        log.info("Delete student successfully {}", id);
    }
}
