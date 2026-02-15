package ma.elhanchir.batch.repository;

import ma.elhanchir.batch.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
