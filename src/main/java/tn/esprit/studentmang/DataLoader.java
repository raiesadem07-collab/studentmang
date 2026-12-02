package tn.esprit.studentmang;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import tn.esprit.studentmang.entity.Student;
import tn.esprit.studentmang.repository.StudentRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final StudentRepository repository;

    public DataLoader(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Student("Ahmed", "Ben Ali", "ahmed.benali@esprit.tn"));
            repository.save(new Student("Sarra", "Trabelsi", "sarra.trabelsi@esprit.tn"));
        }
    }
}
