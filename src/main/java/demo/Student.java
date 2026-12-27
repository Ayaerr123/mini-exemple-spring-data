package demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "STUDENTS")
public class Student {
    @Id
    // La base attribue cet identifiant lors de l'insertion.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "NAME")
    private String name;

    // mappedBy désigne le champ student de StudyTask qui porte la clé étrangère.
    @OneToMany(mappedBy = "student")
    private List<StudyTask> tasks = new ArrayList<>();

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<StudyTask> getTasks() {
        return tasks;
    }

    public void setTasks(List<StudyTask> tasks) {
        this.tasks = tasks;
    }

    // Si la tâche change d'étudiant, on la retire de l'ancienne liste avant de synchroniser les deux côtés.
    public void addTask(StudyTask task) {
        Student previous = task.getStudent();
        if (previous != null && previous != this) {
            previous.getTasks().remove(task);
        }
        if (!tasks.contains(task)) {
            tasks.add(task);
        }
        task.setStudent(this);
    }
}
