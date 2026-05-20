
package com.student.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class StudentFee {

    @Id
    @GeneratedValue
    private Long id;

    private Long studentId;
    private Double totalFee;
    private Double discount;
    private Double finalFee;
    private Double paidAmount;
    private Double pendingAmount;

    // ✅ ALL GETTERS & SETTERS

    public Long getId() { return id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public Double getTotalFee() { return totalFee; }
    public void setTotalFee(Double totalFee) { this.totalFee = totalFee; }

    public Double getDiscount() { return discount; }
    public void setDiscount(Double discount) { this.discount = discount; }

    public Double getFinalFee() { return finalFee; }
    public void setFinalFee(Double finalFee) { this.finalFee = finalFee; }

    public Double getPaidAmount() { return paidAmount; }
    public void setPaidAmount(Double paidAmount) { this.paidAmount = paidAmount; }

    public Double getPendingAmount() { return pendingAmount; }
    public void setPendingAmount(Double pendingAmount) { this.pendingAmount = pendingAmount; }
}