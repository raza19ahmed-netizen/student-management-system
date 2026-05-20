
package com.student.management.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class FeeStructure {

    @Id
    @GeneratedValue
    private Long id;

    private String course;
    private Double totalFee;
}
