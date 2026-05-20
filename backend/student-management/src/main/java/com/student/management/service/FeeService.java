
package com.student.management.service;

import com.student.management.repository.StudentFeeRepository;
import com.student.management.repository.PaymentRepository;
import com.student.management.dto.PaymentDTO;
import com.student.management.entity.Payment;
import com.student.management.entity.StudentFee;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class FeeService {

    @Autowired
    private StudentFeeRepository feeRepo;

    @Autowired
    private PaymentRepository paymentRepo;

    public void payFee(PaymentDTO dto) {

        StudentFee fee = feeRepo.findByStudentId(dto.getStudentId());
        
        if (fee == null) {
        throw new RuntimeException("Fee record not found");
    }

    // 🔥 NULL SAFE
    Double paid = fee.getPaidAmount() == null ? 0 : fee.getPaidAmount();

    fee.setPaidAmount(paid + dto.getAmount());

    double pending = fee.getFinalFee() - fee.getPaidAmount();
    fee.setPendingAmount(pending);

    feeRepo.save(fee);

        Payment p = new Payment();
        p.setStudentId(dto.getStudentId());
        p.setAmount(dto.getAmount());
        p.setMode(dto.getMode());
        p.setDate(LocalDate.now());

        paymentRepo.save(p);
    }

    public StudentFee getStudentFee(Long id) {
        return feeRepo.findByStudentId(id);
    }
}
