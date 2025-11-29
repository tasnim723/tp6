package org.mdw32.tp_3.controller;




import jakarta.validation.Valid;
import org.mdw32.tp_3.entity.Student;
import org.mdw32.tp_3.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    /**
     * Récupérer tous les étudiants (accessible à tous les utilisateurs authentifiés)
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = repository.findAll();
        return ResponseEntity.ok(students);
    }

    /**
     * Récupérer un étudiant par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Créer un nouvel étudiant
     */
    @PostMapping
    public ResponseEntity<?> createStudent(@Valid @RequestBody Student student) {
        // Validation de l'âge (au moins 20 ans)
        if (student.getAge() < 20) {
            return ResponseEntity.badRequest()
                    .body("Student must be at least 20 years old");
        }

        Student savedStudent = repository.save(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    /**
     * Mettre à jour un étudiant existant
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody Student student) {

        // Vérifier que l'étudiant existe
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        // Validation de l'âge
        if (student.getAge() < 20) {
            return ResponseEntity.badRequest()
                    .body("Student must be at least 20 years old");
        }

        student.setId(id);
        Student updatedStudent = repository.save(student);
        return ResponseEntity.ok(updatedStudent);
    }

    /**
     * Supprimer un étudiant (réservé aux ADMIN)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}