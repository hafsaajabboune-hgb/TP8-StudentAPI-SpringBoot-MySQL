package ma.fst.studentapi.service;

import ma.fst.studentapi.dto.StudentRequestDTO;
import ma.fst.studentapi.dto.StudentResponseDTO;
import ma.fst.studentapi.entity.Student;
import ma.fst.studentapi.exception.ResourceNotFoundException;
import ma.fst.studentapi.mapper.StudentMapper;
import ma.fst.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

/**
 * Service métier pour la gestion des étudiants
 * Contient toute la logique de l'application
 *
 * @author VOTRE_NOM
 */
@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponseDTO addStudent(StudentRequestDTO dto) {
        logger.info("Création d'un nouvel étudiant: {}", dto.email());
        Student student = studentMapper.toEntity(dto);
        Student savedStudent = studentRepository.save(student);
        logger.info("Étudiant créé avec ID: {}", savedStudent.getId());
        return studentMapper.toResponseDTO(savedStudent);
    }

    public List<StudentResponseDTO> getAllStudents() {
        logger.info("Récupération de tous les étudiants");
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toResponseDTO)
                .toList();
    }

    public StudentResponseDTO getStudentById(Long id) {
        logger.info("Recherche étudiant ID: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Étudiant non trouvé ID: {}", id);
                    return new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id);
                });
        return studentMapper.toResponseDTO(student);
    }

    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        logger.info("Mise à jour étudiant ID: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Étudiant non trouvé pour mise à jour ID: {}", id);
                    return new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id);
                });

        studentMapper.updateEntityFromDTO(dto, student);
        Student updatedStudent = studentRepository.save(student);
        logger.info("Étudiant ID: {} mis à jour avec succès", id);

        return studentMapper.toResponseDTO(updatedStudent);
    }

    public void deleteStudent(Long id) {
        logger.info("Suppression étudiant ID: {}", id);
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> {
                    logger.error("Étudiant non trouvé pour suppression ID: {}", id);
                    return new ResourceNotFoundException("Étudiant introuvable avec l'id : " + id);
                });
        studentRepository.delete(student);
        logger.info("Étudiant ID: {} supprimé avec succès", id);
    }
}