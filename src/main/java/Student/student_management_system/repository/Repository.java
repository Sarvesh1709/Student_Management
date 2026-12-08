package Student.student_management_system.repository;

import Student.student_management_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Student, Long> {
}
