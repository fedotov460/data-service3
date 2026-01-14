package ru.rksp.data_service3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.rksp.data_service3.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}