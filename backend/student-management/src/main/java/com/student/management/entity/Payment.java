
package com.student.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDate;

 @Entity
public class Payment {

    @Id
    @GeneratedValue
    private Long id;

    private Long studentId;
    private Double amount;
    private String mode;
    private LocalDate date;

    // ✅ GETTERS & SETTERS

    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setAmount(Double amount) { this.amount = amount; }
    public void setMode(String mode) { this.mode = mode; }
    public void setDate(LocalDate date) { this.date = date; }
    public Long getStudentId() { return studentId; }
public Double getAmount() { return amount; }
public String getMode() { return mode; }
public LocalDate getDate() { return date; }
}