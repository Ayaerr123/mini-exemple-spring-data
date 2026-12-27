package demo;

import demo.repository.StudyTaskRepository;
import org.junit.Test;
import org.springframework.boot.SpringApplication;

import static org.junit.Assert.assertEquals;

public class SpringDataTest {
    @Test
    public void demoSavesOneTask() {
        // Start the demo with an empty in-memory database.
        try (var app = SpringApplication.run(test.class,
                "--spring.datasource.url=jdbc:h2:mem:demo",
                "--spring.jpa.hibernate.ddl-auto=create-drop")) {

            StudyTaskRepository tasks = app.getBean(StudyTaskRepository.class);
            assertEquals(1, tasks.count());

            // On relit la tâche pour vérifier aussi ses liens avec l'étudiant et la matière.
            StudyTask task = tasks.findAll().get(0);
            assertEquals("manal", task.getStudent().getName());
            assertEquals("Mathematics", task.getSubject().getName());
            assertEquals("Analysis homework", task.getTitle());
        }
    }
}

