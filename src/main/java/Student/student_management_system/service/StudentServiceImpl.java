package Student.student_management_system.service;

import Student.student_management_system.entity.Student;
import Student.student_management_system.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private Repository Repository;

    @Override
    public Student createStudent(Student student) {
        return Repository.save(student);
    }

    @Override
    public List<Student> getAllStudent() {
        return Repository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return Repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id);
        student.setName(studentDetails.getName());
        student.setId(student.getId());
        student.setEmail(student.getEmail());
        student.setCollege(student.getCollege());
        student.setCourse(student.getCourse());
        return Repository.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        Repository.delete(student);
    }
}
