package project.kiemtra.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.kiemtra.enity.Student;
import project.kiemtra.repository.StudentRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepository studentRepository;

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAllStudents() {

        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {

        Student student = studentRepository.findById(id)
                .orElse(null);

        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ko co hoc sinh");
        }

        return ResponseEntity.ok(student);
    }

    @PostMapping
    public ResponseEntity<?> createStudent(
            @RequestBody Student student
    ) {

        Student savedStudent = studentRepository.save(student);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student
    ) {

        Student existingStudent = studentRepository.findById(id)
                .orElse(null);

        if (existingStudent == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ko co hoc sinh");
        }

        existingStudent.setFullName(student.getFullName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setGpa(student.getGpa());

        studentRepository.save(existingStudent);

        return ResponseEntity.ok(existingStudent);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> patchStudent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        Student student = studentRepository.findById(id)
                .orElse(null);

        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ko co hoc sinh");
        }

        if (updates.containsKey("fullName")) {
            student.setFullName(
                    updates.get("fullName").toString()
            );
        }

        if (updates.containsKey("email")) {
            student.setEmail(
                    updates.get("email").toString()
            );
        }

        if (updates.containsKey("gpa")) {
            student.setGpa(
                    Double.valueOf(updates.get("gpa").toString())
            );
        }

        studentRepository.save(student);

        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {

        Student student = studentRepository.findById(id)
                .orElse(null);

        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ko co hoc sinh");
        }

        studentRepository.delete(student);

        return ResponseEntity.noContent().build();
    }
}
