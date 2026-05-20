
package com.student.management.controller;

import com.student.management.entity.Payment;
import com.student.management.repository.PaymentRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentRepository repo;

    @GetMapping("/{studentId}")
    public List<Payment> getPayments(@PathVariable Long studentId) {
        return repo.findByStudentId(studentId);
    }
}