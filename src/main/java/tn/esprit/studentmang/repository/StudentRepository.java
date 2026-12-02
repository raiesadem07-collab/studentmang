package tn.esprit.studentmang.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.studentmang.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
