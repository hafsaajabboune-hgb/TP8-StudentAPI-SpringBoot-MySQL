package ma.fst.studentapi.entity;

import jakarta.persistence.*;

/**
 * Entité représentant un étudiant dans la base de données
 * Table: students
 *
 * @author VOTRE_NOM
 * @version 1.0
 * @since 2026
 */
@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Identifiant unique auto-généré

    @Column(nullable = false, length = 100)
    private String firstName;  // Prénom de l'étudiant (obligatoire)

    @Column(nullable = false, length = 100)
    private String lastName;  // Nom de famille (obligatoire)

    @Column(nullable = false, unique = true, length = 150)
    private String email;  // Email unique (obligatoire)

    @Column(nullable = false, length = 100)
    private String major;  // Filière (obligatoire)

    @Column(nullable = false)
    private Integer age;  // Âge entre 17 et 100 ans

    // Constructeur par défaut requis par JPA
    public Student() {
    }

    // Getters et Setters avec commentaires
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}