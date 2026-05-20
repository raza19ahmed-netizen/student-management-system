
package com.student.management.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.student.management.entity.Payment;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByStudentId(Long studentId);
}
