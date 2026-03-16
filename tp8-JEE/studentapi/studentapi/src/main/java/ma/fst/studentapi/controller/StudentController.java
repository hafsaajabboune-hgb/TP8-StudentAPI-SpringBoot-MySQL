package ma.fst.studentapi.controller;

import jakarta.validation.Valid;
import ma.fst.studentapi.dto.StudentRequestDTO;
import ma.fst.studentapi.dto.StudentResponseDTO;
import ma.fst.studentapi.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des étudiants
 * Points d'entrée de l'API
 *
 * @author VOTRE_NOM
 * @version 1.0
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * Crée un nouvel étudiant
     * @param dto Données de l'étudiant à créer
     * @return Étudiant créé avec son ID
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponseDTO addStudent(@Valid @RequestBody StudentRequestDTO dto) {
        return studentService.addStudent(dto);
    }

    /**
     * Récupère tous les étudiants
     * @return Liste de tous les étudiants
     */
    @GetMapping
    public List<StudentResponseDTO> getAllStudents() {
        return studentService.getAllStudents();
    }

    /**
     * Récupère un étudiant par son ID
     * @param id Identifiant de l'étudiant
     * @return Étudiant correspondant
     */
    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    /**
     * Modifie un étudiant existant
     * @param id Identifiant de l'étudiant à modifier
     * @param dto Nouvelles données
     * @return Étudiant modifié
     */
    @PutMapping("/{id}")
    public StudentResponseDTO updateStudent(@PathVariable Long id,
                                            @Valid @RequestBody StudentRequestDTO dto) {
        return studentService.updateStudent(id, dto);
    }

    /**
     * Supprime un étudiant
     * @param id Identifiant de l'étudiant à supprimer
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}