package demo;

import demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@SpringBootApplication
public class test implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(test.class, args);
    }

    @Autowired StudentRepository students;
    @Autowired SubjectRepository subjects;
    @Autowired StudyTaskRepository tasks;

    @Override
    // Spring valide les écritures à la fin de run et les annule en cas de RuntimeException.
    @Transactional
    public void run(String... args) {
        // On enregistre la matière et l'étudiant avant la tâche qui référence leurs identifiants.
        Subject subject = new Subject("Mathematics");
        subjects.save(subject);

        Student student = new Student("manal");
        students.save(student);

        StudyTask task = new StudyTask("Analysis homework", LocalDate.now(), false, student, subject);
        tasks.save(task);

        System.out.println("Task ID = " + task.getId());
    }
}
