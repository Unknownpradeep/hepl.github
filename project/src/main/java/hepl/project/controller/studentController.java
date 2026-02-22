package hepl.project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hepl.project.payload.dto.studentDto;
import hepl.project.payload.response.ApiResponses;
import hepl.project.service.studentservice;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class studentController {

    private final studentservice studentservice;

    @PostMapping
    public ResponseEntity<ApiResponses> save(@RequestBody studentDto dto) {
        return ResponseEntity.ok(
                new ApiResponses("201", "Success", studentservice.createStudent(dto))
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponses> getAll() {
        return ResponseEntity.ok(
                new ApiResponses("200", "Success", studentservice.getAllStudents())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponses> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                new ApiResponses("200", "Success", studentservice.getStudentById(id))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponses> update(@PathVariable Long id,
                                               @RequestBody studentDto dto) {
        return ResponseEntity.ok(
                new ApiResponses("200", "Success", studentservice.updateStudent(id, dto))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponses> delete(@PathVariable Long id) {
        studentservice.deleteStudent(id);
        return ResponseEntity.ok(new ApiResponses("200", "Deleted", null));
    }
}