package com.skill13;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000", "*"})
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping
    public List<Student> getAllStudents() {
        List<Student> students = service.getAllStudents();
        System.out.println("[GET /students] Returning " + students.size() + " students");
        students.forEach(s -> System.out.println("  - ID: " + s.getId() + ", Name: " + s.getName()));
        return students;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        Optional<Student> student = service.getStudentById(id);
        if (student.isPresent()) {
            System.out.println("[GET /students/" + id + "] Returning student: " + student.get().getName());
            return student.get();
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

    @GetMapping("/test")
    public String test() {
        System.out.println("[GET /students/test] Test endpoint called");
        return "Backend is working!";
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        System.out.println("[POST /students] Received student request");
        System.out.println("  - Name: " + student.getName());
        System.out.println("  - Name is null: " + (student.getName() == null));
        System.out.println("  - Name is empty: " + (student.getName() != null && student.getName().isEmpty()));
        
        Student saved = service.addStudent(student);
        
        System.out.println("[POST /students] Student saved successfully");
        System.out.println("  - ID: " + saved.getId() + ", Name: " + saved.getName());
        
        return saved;
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        System.out.println("[PUT /students/" + id + "] Updating student");
        Student updated = service.updateStudent(id, studentDetails);
        if (updated != null) {
            System.out.println("  - Updated to: " + updated.getName());
            return updated;
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        System.out.println("[DELETE /students/" + id + "] Deleting student");
        boolean deleted = service.deleteStudent(id);
        if (deleted) {
            System.out.println("  - Student deleted successfully");
            return "Student deleted successfully";
        } else {
            throw new RuntimeException("Student not found with id: " + id);
        }
    }
}