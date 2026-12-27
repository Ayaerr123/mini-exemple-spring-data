package demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "STUDY_TASKS")
public class StudyTask {
    @Id
    // La base attribue cet identifiant lors de l'insertion.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TITLE")
    private String title;

    @Column(name = "DUE_DATE")
    private LocalDate dueDate;

    @Column(name = "COMPLETED")
    private boolean completed;

    // Plusieurs tâches peuvent partager cette référence obligatoire.
    @ManyToOne(optional = false)
    @JoinColumn(name = "STUDENT_ID", nullable = false)
    private Student student;

    // Plusieurs tâches peuvent partager cette référence obligatoire.
    @ManyToOne(optional = false)
    @JoinColumn(name = "SUBJECT_ID", nullable = false)
    private Subject subject;

    public StudyTask() {
    }

    public StudyTask(String title, LocalDate dueDate, boolean completed,Student student, Subject subject) {
        this.title = title;
        this.dueDate = dueDate;
        this.completed = completed;
        this.subject = subject;
        // addTask ajoute la tâche à la liste et renseigne aussi son champ student.
        student.addTask(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }
}
