package demo.repository;

import demo.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// Spring Data fournit les méthodes de JpaRepository pour Student, dont l'identifiant est de type Long.
public interface StudentRepository extends JpaRepository<Student, Long> {
}
