package hepl.project.service;

import java.util.List;

import hepl.project.payload.dto.studentDto;

public interface studentservice {

    studentDto createStudent(studentDto dto);

    List<studentDto> getAllStudents();

    studentDto getStudentById(Long id);

    studentDto updateStudent(Long id, studentDto dto);

    void deleteStudent(Long id);
}