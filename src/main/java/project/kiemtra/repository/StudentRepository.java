package project.kiemtra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.kiemtra.enity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
