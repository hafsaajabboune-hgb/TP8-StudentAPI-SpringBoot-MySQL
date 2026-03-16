package ma.fst.studentapi.mapper;

import ma.fst.studentapi.dto.StudentRequestDTO;
import ma.fst.studentapi.dto.StudentResponseDTO;
import ma.fst.studentapi.entity.Student;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Mapper manuel pour convertir entre entités et DTOs
 * Pas de bibliothèque externe pour mieux comprendre le processus
 *
 * @author VOTRE_NOM
 */
@Component
public class StudentMapper {

    private static final Logger logger = LoggerFactory.getLogger(StudentMapper.class);

    /**
     * Convertit un DTO de requête en entité JPA
     * @param dto Données reçues du client
     * @return Entité Student prête à être sauvegardée
     */
    public Student toEntity(StudentRequestDTO dto) {
        logger.info("Conversion DTO -> Entité: {}", dto.email());
        Student student = new Student();
        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setMajor(dto.major());
        student.setAge(dto.age());
        return student;
    }

    /**
     * Convertit une entité en DTO de réponse
     * @param student Entité de la base de données
     * @return DTO à envoyer au client
     */
    public StudentResponseDTO toResponseDTO(Student student) {
        logger.info("Conversion Entité -> DTO pour étudiant ID: {}", student.getId());
        return new StudentResponseDTO(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getMajor(),
                student.getAge()
        );
    }

    /**
     * Met à jour une entité existante avec les données du DTO
     * @param dto Nouvelles données
     * @param student Entité existante à modifier
     */
    public void updateEntityFromDTO(StudentRequestDTO dto, Student student) {
        logger.info("Mise à jour étudiant ID: {}", student.getId());
        student.setFirstName(dto.firstName());
        student.setLastName(dto.lastName());
        student.setEmail(dto.email());
        student.setMajor(dto.major());
        student.setAge(dto.age());
    }
}