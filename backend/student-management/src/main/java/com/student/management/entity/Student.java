package com.student.management.entity;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
private String firstName;
private String lastName;
private String gender;
private LocalDate dateOfBirth;
private String email;
private String phoneNumber;
private String address;
private String city;
private String state;
private String country;
private String rollNumber;
private String department;
private String course;
private Integer semester;
private Integer year;
private Integer batch;
@Column(name = "photo")
private String photo;
    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender){
        this.gender = gender;
    }
    
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth){
        this.dateOfBirth = dateOfBirth;
    }
   
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }
    
    public String getAddress() {
       return address;
    }
    
    public void setAddress(String address){
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    public void setCity(String city){
        this.city = city;
    }
    public String getState() {
    return state;
    }
    public void setState(String state){
        this.state = state;
    }
    
    public String getCountry() {
       return country;
    }
    public void setCountry(String country){
        this.country = country;
    }
    public String getCourse() {
        return course;
    }
    
    public String getRollNumber() {
    return rollNumber;
    }
    public void setRollNumber(String rollNumber){
        this.rollNumber = rollNumber;
    }
    
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    
    public Integer getSemester() {
    return semester;
    }
    public void setSemester(Integer semester){
        this.semester = semester;
    }
    
    public Integer getYear() {
    return year;
    }
    public void setYear(Integer year){
        this.year = year;
    }
   
    public void setCourse(String course) {
        this.course = course;
    }
    
    public String getPhoto(){
        return photo;
    }
    
    public void setPhoto(String photo){
        this.photo = photo;
    }
     public Integer getBatch(){
        return batch;
    }
    
    public void setBatch(Integer batch){
        this.batch = batch;
    }
    
}