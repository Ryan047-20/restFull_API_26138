package com.example.question2_student_api.Controller;

import com.example.question2_student_api.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();

    public StudentController() {
        // 5 sample students (different majors + GPAs)
        students.add(new Student(1L, "Ryan", "shema", "ryan@example.com", "engineering", 4.8));
        students.add(new Student(2L, "ken", "manzi", "manzi@example.com", "Business", 4.2));
        students.add(new Student(3L, "kelia", "keza", "keza@example.com", "Computer Science", 4.5));
        students.add(new Student(4L, "david", "Ntwari", "Ntwari@example.com", "english", 4.9));
        students.add(new Student(5L, "kevin", "Ngabo", "Ngabo@example.com", "finance", 4.3));
    }

    // GET /api/students - Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // GET /api/students/{studentId} - Get student by ID
    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long studentId) {
        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // GET /api/students/major/{major} - Get all students by major
    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }
        return result;
    }

    // GET /api/students/filter?gpa={minGpa} - Filter by GPA >= minGpa
    @GetMapping("/filter")
    public List<Student> filterByGpa(@RequestParam Double gpa) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getGpa() >= gpa) {
                result.add(s);
            }
        }
        return result;
    }

    // POST /api/students - Register new student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // PUT /api/students/{studentId} - Update student info
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long studentId, @RequestBody Student updated) {
        for (Student s : students) {
            if (s.getStudentId().equals(studentId)) {
                s.setFirstName(updated.getFirstName());
                s.setLastName(updated.getLastName());
                s.setEmail(updated.getEmail());
                s.setMajor(updated.getMajor());
                s.setGpa(updated.getGpa());
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}

