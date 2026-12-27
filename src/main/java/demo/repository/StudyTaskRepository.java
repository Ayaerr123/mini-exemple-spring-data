package demo.repository;

import demo.StudyTask;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Spring Data fournit les méthodes de JpaRepository pour StudyTask, dont l'identifiant est de type Long.
public interface StudyTaskRepository extends JpaRepository<StudyTask, Long> {
    List<StudyTask> findByStudentId(Long studentId);
    List<StudyTask> findByStudentIdAndCompletedFalseOrderByDueDateAsc(Long studentId);
}
