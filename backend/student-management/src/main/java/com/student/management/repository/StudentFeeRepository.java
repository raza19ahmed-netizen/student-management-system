



package com.student.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.management.entity.StudentFee;

public interface StudentFeeRepository extends JpaRepository<StudentFee, Long> {

    StudentFee findByStudentId(Long studentId);

}