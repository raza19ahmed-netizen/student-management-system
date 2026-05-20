package com.student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.management.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
    
    Boolean existsByEmail(String email);

    Boolean existsByRollNumber(String rollNumber);
    Student findByEmail(String email);

    Student findByRollNumber(String rollNumber);
}
