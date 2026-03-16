package ma.fst.studentapi.dto;

/**
 * DTO pour les réponses API (données renvoyées au client)
 * Inclut l'ID généré par la base de données
 *
 * @author VOTRE_NOM
 * @version 1.0.0
 */
public record StudentResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String major,
        Integer age
) {
    // Méthode pour formater l'affichage
    public String getFullName() {
        return firstName + " " + lastName;
    }
}