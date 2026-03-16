package ma.fst.studentapi.dto;

import jakarta.validation.constraints.*;

/**
 * DTO pour les requêtes entrantes (création et modification d'étudiant)
 * Utilise les annotations de validation pour contrôler les données
 *
 * @author VOTRE_NOM
 * @project Student API
 */
public record StudentRequestDTO(

        @NotBlank(message = "Le prénom est obligatoire")
        @Size(min = 2, max = 50, message = "Le prénom doit contenir entre 2 et 50 caractères")
        String firstName,

        @NotBlank(message = "Le nom est obligatoire")
        @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
        String lastName,

        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Format d'email invalide")
        @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Email invalide")
        String email,

        @NotBlank(message = "La filière est obligatoire")
        @Size(min = 3, max = 100, message = "La filière doit contenir entre 3 et 100 caractères")
        String major,

        @NotNull(message = "L'âge est obligatoire")
        @Min(value = 17, message = "L'âge minimal est 17 ans")
        @Max(value = 100, message = "L'âge maximal est 100 ans")
        Integer age
) {
        // Méthode utilitaire pour afficher les informations
        public String displayInfo() {
                return String.format("Étudiant: %s %s (%s)", firstName, lastName, email);
        }
}