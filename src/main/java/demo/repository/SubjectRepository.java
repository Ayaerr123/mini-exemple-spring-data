package demo.repository;

import demo.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data fournit les méthodes de JpaRepository pour Subject, dont l'identifiant est de type Long.
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
